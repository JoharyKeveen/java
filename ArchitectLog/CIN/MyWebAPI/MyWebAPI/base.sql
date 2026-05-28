create table essai(
    id int
);

create table test(
    id int
);

insert into test values(3);

insert into essai values(1);
insert into essai values(2);
insert into essai values(3);

create database sante;

create table personne(
    id varchar(20) primary key,
    nom varchar(255),
    prenom varchar(255),
    date_naissance date
);

create table antecedents(
    id int primary key,
    idpers varchar(20),
    antecedent_type varchar(255),
    foreign key (idpers) references  personne (id)
);

create table info(
    id varchar(20),
    allergies varchar(255),
    foreign key (id) references  personne (id)
);


insert into antecedents values(1,'M0001','tapa tanana');
insert into antecedents values(2,'M0002','operation du coeur');
insert into antecedents values(3,'F0001','appendicite');
insert into antecedents values(4,'F0002','accident de voiture');

insert into info values('M0001','fruits de mer');
insert into info values('M0002','chocolat');
insert into info values('F0001','tsisy');
insert into info values('F0002','tsy fatatra');


insert into personne values('M0001','Rakoto','Jean','2001-01-01');
insert into personne values('M0002','Randria','Paul','2002-03-04'); 
insert into personne values('F0001','Rajonson','Jeanne','2004-08-12');
insert into personne values('F0002','Rasoa','Fitia','2003-06-07');

insert into info values('M0002',null,'chocolat');
insert into info values('M0001','tapa-tanana',null);
insert into info values('F0001',null,'fruits de mer');
insert into info values('F0002','appendicite',null);

SELECT * FROM personne WHERE id = 'M0002';

create database foncier;
    use foncier;
 create table propriete(
    idpers varchar(20) primary key,
    terrain varchar(255),
    superficie double precision
 );

use foncier;
 insert into propriete values('M0001','t1',40);
 insert into propriete values('M0002','t2',20);
 insert into propriete values('F0001','t3',90);
 insert into propriete values('F0002','t3',50);
 


create database financier;

    create table banque(
        idpers varchar(20) primary key,
        solde double precision,
        banque varchar(255)
    );

    insert into banque values('M0001',1200000,'BNI');
    insert into banque values('M0002',2300000,'BMOI');
    insert into banque values('F0001',1700000,'BFV');
    insert into banque values('F0002',1900000,'BNI');