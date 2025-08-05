CREATE TABLE donor (
                       email VARCHAR(255) PRIMARY KEY,
                       full_name VARCHAR(255) NOT NULL
);

CREATE TABLE beneficiary (
                             email VARCHAR(255) PRIMARY KEY,
                             full_name VARCHAR(255) NOT NULL
);

CREATE TABLE donation (
                          id VARCHAR(255) PRIMARY KEY,
                          donor_email VARCHAR(255) REFERENCES donor(email),
                          psp_payment_id VARCHAR(255) NOT NULL,
                          psp_type VARCHAR(50) NOT NULL,
                          amount INTEGER NOT NULL,
                          payment_instant TIMESTAMP NOT NULL,
                          verification_status VARCHAR(50) NOT NULL,
                          creation_instant TIMESTAMP NOT NULL
);

CREATE TABLE help (
                      id VARCHAR(255) PRIMARY KEY,
                      beneficiary_email VARCHAR(255) REFERENCES beneficiary(email),
                      psp_payment_id VARCHAR(255) NOT NULL,
                      psp_type VARCHAR(50) NOT NULL,
                      amount INTEGER NOT NULL,
                      payment_instant TIMESTAMP NOT NULL,
                      verification_status VARCHAR(50) NOT NULL,
                      accident_description TEXT NOT NULL,
                      creation_instant TIMESTAMP NOT NULL
);