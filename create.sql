create database toymodel;
create table user (
	id int auto_increment primary key comment '主键ID',
    user_name varchar(50) not null,
    password varchar(255) not null,
    create_time timestamp not null default current_timestamp comment '创建时间',
    update_time timestamp not null default current_timestamp on update current_timestamp comment '最后修改时间',
    unique key idx_username (user_name)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='用户信息表';

create table article (
	id int auto_increment primary key comment '主键ID',
    user_id int not null default '0' comment '作者ID',
    title varchar(120) not null default '' comment '文章标题',
    summary varchar(300) not null default '' comment '文章摘要',
    picture varchar(128) not null default '' comment '文章头图',
    create_time timestamp not null default current_timestamp comment '创建时间',
    update_time timestamp not null default current_timestamp on update current_timestamp comment '最后修改时间',
    key idx_title (title)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='文章表';

create table article_detail (
	id int auto_increment primary key comment '主键ID',
    article_id int unsigned not null default '0' comment '文章ID',
    content longtext comment '文章内容',
    deleted tinyint not null default '0' comment '是否删除',
    create_time timestamp not null default current_timestamp comment '创建时间',
    update_time timestamp not null default current_timestamp on update current_timestamp comment '最后修改时间',
    key idx_article (article_id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='文章详情表';