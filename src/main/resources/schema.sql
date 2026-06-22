create table companies(
id int auto_increment primary key,
name varchar(100) not null,
industry varchar(100),
location varchar(100),
website varchar(255),
notes text,
created_at timestamp default current_timestamp
);

create table roles(
id int auto_increment primary key,
companyId int not null,
jobTitle varchar(100) not null,
roleType enum('SDE', 'Data', 'DevOps', 'Other'),
workMode enum('remote', 'hybrid', 'onsite'),
ctcMin int,
ctcMax int,
constraint fkRoleCompany foreign key (companyId)
references companies(id) on delete cascade
);

create table applications(
id int auto_increment primary key,
roleId int not null,
dateApplied date not null,
source enum('LinkedIn','referral','campus','direct','other'),
currentStatus enum('applied','inProgress','rejected','offerRecieved','withdrawn') default 'applied', 
lastUpdated timestamp default current_timestamp on update current_timestamp,
constraint fkAppRole foreign key (roleId) references roles(id) on delete cascade
);

create table stages(
id int auto_increment primary key,
applicationId int not null,
type enum('OA','technical','HR','managerial'),
scheduledDate date,
outcome enum('cleared','rejected','pending') default 'pending',
feedbackNotes text,
constraint fkStageApp foreign key (applicationId) references application(id) on delete cascade
);

create table contacts(
id int auto_increment primary key,
companyId int not null,
name varchar(100) not null,
designation varchar(100),
howYouKnow varchar(256),
linkedinUrl varchar(256),
constraint fkContactCompany foreign key (companyId) references companies(id) on delete cascade
);

create table referrals(
id int auto_increment primary key,
applicationId int not null,
contactId int not null,
constraint fkReferralApp foreign key (applicationId) references applications(id) on delete cascade,
constraint fkReferralContact foreign key (contactId) references contacts(id) on delete cascade
);

create table reminders (
id int auto_increment primary key,
applicationId int not null,
followUpDate date not null,
message text,
status enum('pending', 'done') default 'pending',
constraint fkReminderAoo foreign key (applicationId) references applications(id) on delete cascade
);

create table offers(
id int auto_increment primary key,
applicationId int not null,
ctc int,
joiningDate date,
deadlineToAccept date,
notes text,
constraint fkOffersApp foreign key (applicationId) references applications(id) on delete cascade
);

create table documents(
id int auto_increment primary key,
applicationId int not null,
resumeVersion varchar(50),
coverLetter text,
constraint fkDocApp foreign key (applicationId) references applications(id) on delete cascade
);






