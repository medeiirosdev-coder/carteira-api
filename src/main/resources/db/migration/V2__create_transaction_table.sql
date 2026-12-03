CREATE TABLE transactions(

    id UUID PRIMARY KEY,
    amount NUMERIC(19,2) NOT NULL,
    type VARCHAR(40) NOT NULL,
    transaction_date TIMESTAMP NOT NULL,
    user_id UUID NOT NULL REFERENCES users(id)


)