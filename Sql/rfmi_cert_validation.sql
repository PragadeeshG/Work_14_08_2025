create table if not exists rfmi_cert_validation(
cert_validation_response_code bigint not null,
cert_validation_response_name varchar(255) null,
cert_validation_response_desc varchar(255) null,
remarks varchar(255) null,
creation_date varchar(255) null,
modified_date varchar(255) null,
entity_state varchar(255) null,
constraint rfmi_cert_validation_pk primary key(cert_validation_response_code));