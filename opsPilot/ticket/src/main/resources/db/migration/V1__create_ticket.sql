Create Table ticket (
    id uuid Primary Key,
    tenant_id uuid Not Null,
    title varchar(200) Not Null,
    description text,
    status varchar(200) Not Null,
    priority varchar(10) Not Null,
    version bigint Not Null Default 0,
    created_at timestamp Not Null Default now()
);


