package http;

import org.apache.commons.io.IOUtils;
import org.apache.http.HttpHost;
import org.apache.http.HttpResponse;
import org.apache.http.client.HttpClient;
import org.apache.http.client.config.RequestConfig;
import org.apache.http.client.methods.HttpGet;
import org.apache.http.client.methods.HttpPost;
import org.apache.http.client.methods.HttpPut;
import org.apache.http.conn.ssl.SSLConnectionSocketFactory;
import org.apache.http.conn.ssl.SSLContexts;
import org.apache.http.conn.ssl.TrustSelfSignedStrategy;
import org.apache.http.entity.StringEntity;
import org.apache.http.impl.client.HttpClients;
import org.apache.http.impl.conn.PoolingHttpClientConnectionManager;

import javax.net.ssl.SSLContext;
import java.io.IOException;
import java.io.InputStream;
import java.io.StringWriter;
import java.security.KeyManagementException;
import java.security.KeyStore;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.util.HashMap;
import java.util.Map;

public class Http {
  private HttpClient client                = null;
  private RequestConfig config             = null;
  private HttpResponse httpResponse;
  private final Map<String,String> headers = new HashMap<>();
  private boolean isReleaseConnection      = true;

  public void setReleaseConnection(boolean releaseConnection) {
    isReleaseConnection = releaseConnection;
  }

  private SSLConnectionSocketFactory getSSLSocketFactory() throws KeyStoreException, NoSuchAlgorithmException, KeyManagementException {
    KeyStore myTrustStore = null;
    SSLContext sslContext = SSLContexts.custom()
        .loadTrustMaterial(myTrustStore,new TrustSelfSignedStrategy())
        .build();
    return new SSLConnectionSocketFactory(sslContext);
  }

  private void init() throws KeyStoreException, NoSuchAlgorithmException, KeyManagementException {
    PoolingHttpClientConnectionManager cm = new PoolingHttpClientConnectionManager();
    cm.setDefaultMaxPerRoute(100);
    client = HttpClients.custom().setSSLSocketFactory(getSSLSocketFactory())
        .setMaxConnPerRoute(100)
        .setMaxConnTotal(1000)
        .setConnectionManager(cm)
        .build();
  }

  public Http() {
    try {
      init();
    } catch (KeyStoreException e) {
      e.printStackTrace();
    } catch (NoSuchAlgorithmException e) {
      e.printStackTrace();
    } catch (KeyManagementException e) {
      e.printStackTrace();
    }
  }

  public HttpResponse post(String uri) throws IOException {
    return post(uri,null,isReleaseConnection);
  }

  public HttpResponse post(String uri, String entity) throws IOException {
    return post(uri,entity,isReleaseConnection);
  }

  public HttpResponse put(String uri) throws IOException {
    return put(uri,null,isReleaseConnection);
  }

  public HttpResponse put(String uri, String entity) throws IOException {
    return put(uri,entity,isReleaseConnection);
  }


  public void addProxy(String hostname,int port,String scheme,boolean state){
    if(state){
      HttpHost proxy = new HttpHost(hostname, port, scheme);
      config = RequestConfig.custom()
          .setProxy(proxy)
          .build();
    }
  }

  public HttpResponse post(String uri, String entity, boolean isClose) throws IOException {
    final HttpPost httpPost = new HttpPost(uri);
    if(headers != null){
      headers.forEach((c, v) -> {
        httpPost.setHeader(c.trim(),v.trim());
      });
    }
    if(entity != null){
      httpPost.setEntity(new StringEntity(entity));
    }
    if(config != null){
      httpPost.setConfig(config);
    }
    this.httpResponse = client.execute(httpPost);
    if(isClose){
      httpPost.releaseConnection();
    }
    return httpResponse;
  }

  public HttpResponse put(String uri, String entity, boolean isClose) throws IOException {
    final HttpPut httpPut = new HttpPut(uri);
    if(headers != null){
      headers.forEach((c, v) -> {
        httpPut.setHeader(c.trim(),v.trim());
      });
    }
    if(entity != null){
      httpPut.setEntity(new StringEntity(entity));
    }
    if(config != null){
      httpPut.setConfig(config);
    }
    this.httpResponse = client.execute(httpPut);
    if(isClose){
      httpPut.releaseConnection();
    }
    return httpResponse;
  }

  public HttpResponse get(String uri) throws IOException {
    return get(uri,isReleaseConnection);
  }

  public HttpResponse get(String uri, boolean isClose) throws IOException {
    final HttpGet httpGet = new HttpGet(uri);
    if(headers != null){
      headers.forEach((c, v) -> {
        httpGet.setHeader(c.trim(),v.trim());
      });
    }
    if(config != null){
      httpGet.setConfig(config);
    }
    this.httpResponse = client.execute(httpGet);
    if(isClose){
      httpGet.releaseConnection();
    }
    return httpResponse;
  }

  public void addHeader(String cle,String value){
    headers.put(cle,value);
  }

  public void clearHeaders(){
    headers.clear();
  }

  public int getStatusCode(){
    return httpResponse.getStatusLine().getStatusCode();
  }

  public InputStream getContentInputStream() throws IOException {
    return httpResponse.getEntity().getContent();
  }

  public String getContentString() throws IOException {
    StringWriter stringWriter = new StringWriter();
    IOUtils.copy(httpResponse.getEntity().getContent(), stringWriter);
    return stringWriter.toString();
  }
}