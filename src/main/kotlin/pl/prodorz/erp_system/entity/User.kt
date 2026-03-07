package pl.prodorz.erp_system.entity

import jakarta.persistence.*

@Entity
@Table(name = "users")
class User(
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    var id: Long? = null,

    var username: String = "",

    // To pole dopisz:
    @Column(unique = true)
    var rfidTag: String? = null,

    var roles: String = "ROLE_USER"
)