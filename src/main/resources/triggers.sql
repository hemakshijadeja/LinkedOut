delimiter //
create trigger afterStageInsert
after insert on stages
for each row
begin
if new.outcome = 'rejected' then
update applications
set currentStatus = 'rejected'
where id = new.applicationId;
elseif new.outcome = 'pending' or new.outcome = 'cleared' then
update applications
set currentStatus = 'inProgress'
where id = new.applicationId and currentStatus = 'applied';
end if;
end //
delimiter ;

delimiter //

create trigger afterStageUpdate
after update on stages
for each row
begin
if new.outcome = 'rejected' and old.outcome != 'rejected' then
update applications
set currentStatus = 'rejected'
where id = new.applicationId;
end if;
end //

delimiter ;

delimiter //

create trigger afterOfferInsert
after insert on offers
for each row 
begin
update applications
set currentStatus = 'offerReceived'
where id = applicationId;
end //

delimiter ;