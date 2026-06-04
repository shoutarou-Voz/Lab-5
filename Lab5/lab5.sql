CREATE DATABASE PolyOE
GO

USE PolyOE
GO


CREATE TABLE Users(
    Id       NVARCHAR(20) NOT NULL,
    Password NVARCHAR(50) NOT NULL,
    Fullname NVARCHAR(50) NOT NULL,
    Email    NVARCHAR(50) NOT NULL,
    Admin    BIT          NOT NULL,
    PRIMARY KEY(Id)
)
GO

INSERT INTO Users (Id, Password, Fullname, Email, Admin)
VALUES ('U01', '123456', N'Nguyễn Minh Anh', 'minhanh@fpt.edu.vn', 0)

INSERT INTO Users (Id, Password, Fullname, Email, Admin)
VALUES ('U02', '123456', N'Trần Thu Hà', 'thuha@fpt.edu.vn', 0)

INSERT INTO Users (Id, Password, Fullname, Email, Admin)
VALUES ('U03', 'admin123', N'Lê Quốc Bảo', 'quocbao@gmail.com', 1)

INSERT INTO Users (Id, Password, Fullname, Email, Admin)
VALUES ('U04', '123456', N'Phạm Hoàng My', 'hoangmy@fpt.edu.vn', 0)

INSERT INTO Users (Id, Password, Fullname, Email, Admin)
VALUES ('U05', '123456', N'Hoàng Đức Nam', 'ducnam@gmail.com', 0)
GO

SELECT * FROM Users
GO
