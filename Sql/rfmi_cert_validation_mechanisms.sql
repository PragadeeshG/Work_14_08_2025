create table if not exists rfmi_cert_validation_mechanisms(
cert_validation_response_code bigint not null,
root_cert_serial varchar(255) null,
inter_cert_serial varchar(255) null,
ssl_check varchar(255) null,
cn_name varchar(255) null,
validity varchar(255) null,
creation_date varchar(255) null,
modified_date varchar(255) null,
entity_state varchar(255) null,
constraint rfmi_cert_validation_mechanisms_pk primary key(cert_validation_response_code));