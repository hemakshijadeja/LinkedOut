DROP TRIGGER IF EXISTS afterOfferInsert;

DELIMITER //

CREATE TRIGGER afterOfferInsert
AFTER INSERT ON offers
FOR EACH ROW
BEGIN
    UPDATE applications 
    SET currentStatus = 'offerReceived' 
    WHERE id = NEW.applicationId;
END //

DELIMITER ;