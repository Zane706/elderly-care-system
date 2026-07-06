package com.neusoft.carecenter.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableField;
import lombok.Data;

import java.time.LocalDate;

@Data
public class Customer {

    @TableId(type = IdType.AUTO)
    private Long id;

    private String name;

    private Integer age;

    /** 性别：男/女 */
    private String gender;

    /** 身份证号 */
    private String idCard;

    /** 出生日期 */
    private LocalDate birthDate;

    /** 入院日期 */
    private LocalDate admissionDate;

    private String room;

    private String bed;

    /** 护理级别 */
    private String level;

    /** 状态：入住/外出/退住 */
    private String status;

    /** 床位占用状态 */
    private String bedState;

    /** 家属联系方式 */
    private String contact;

    /** 膳食分类ID */
    private Long dietTypeId;

    @TableField(exist = false)
    private String dietName;

    /** 饮食要求备注 */
    private String diet;

    /** 健康状态：良好/一般/慢性病/需监护/病危 */
    private String healthStatus;

    /** 既往病史 */
    private String medicalHistory;

    /** 过敏史 */
    private String allergies;

    /** 紧急联系人 */
    private String emergencyContact;

    /** 紧急联系电话 */
    private String emergencyPhone;

    /** 备注 */
    private String notes;
}