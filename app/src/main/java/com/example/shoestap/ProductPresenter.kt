package com.example.shoestap

class ProductPresenter {

    fun returnShoeList(): List<Item> {
        val shoeList = mutableListOf<Item>()

        shoeList.add(
            Item(
                "Para Sacarse pelo de la nariz",
                "https://http2.mlstatic.com/D_NQ_NP_2X_787046-MLA93370196936_092025-F.webp",
                8000.toDouble()

            )
        )

        shoeList.add(
            Item(
                "reloj digital",
                "https://images.openai.com/static-rsc-4/Q75HY_9cRfqWB1MHKX1ZnKx2XBwIuSkEDWjOcjzIK72ULL1gVLqVPacFEhEbH4t_YlwlUfbkuhHMP5CQwUEm_1DFfCGb9tpNtDHmOBG5KHL1hsVolylIe4hAJp7ug8Qa04nh2jvJm2oSsGmFjL68v9CqgQ6VbIQmFk4cDzSezW6Fi7SBabwbdMZ_5sHcdv3u?purpose=fullsize",
                12000.toDouble()
            )
        )

        shoeList.add(
            Item(
                "billetera",
                "https://images.openai.com/static-rsc-4/767lbyE05EPlwL6rA-FIQpcwOxOuRe_dKLvy6a4C3BtpNHdSwUwnpIuXKEgA0Fx-2uHuywOgtAdJ9DFvYYbZTm6Id9CEw4aPrBRWNnwl-DAQVOS4NWGRsrGh_zdAsIzT6WuAnrWzKQ7ta7SJuf2oBtBmjUI3CfnXFtA-Tl7O7vHE-TUhOgfdJIKk_sxcLya8?purpose=fullsize",
                8000.toDouble()
            )
        )

        shoeList.add(
            Item(
                "Bolso",
                "https://images.openai.com/thumbnails/url/G9Hms3icDcndEkJAGADQJ0KliJmmKX9R1DKU7tbaYSVkv8zwUL1Pb1Pn9nw_JUDHdUmiDenHDmguQNbIYsEBAyMiaZ8SL9uuY02xfW3-p--CXHNIpJpcqE2MMoGlSyNBIUOxX5xBDifwEB7PkTIp9vxRyUZYcye9x0w9vq_XtLHoilc3Y0CViROT9HCz8iS3Ubumi2BGL27mYM05nLSY7hOwI4G6J38IMuLxH_1NPVE",
                12000.toDouble()
            )
        )

        shoeList.add(
            Item(
                "pendrive",
                "https://images.openai.com/thumbnails/url/n5wriHicDcnhEoEwAADgJ0oZou6cqzNRSovS9Y_J1sVaaxU9ldfxNnx_v--HSskbU1VzhsWby_ymyCsDI9LIiyzwCFdPtaEV5wUjq3r5P9MKboaDUV6mrmV4RtiKuNgDZqcBS-WMbKO5RXXSTZhy4KKNQ__oPnonRORNxiBKwP3EauRQTY-RxqdZ6Q-bHTfOLoXD86UnMPNsn_YIdkBry3AhqirzzmtvLewIHtEPhIQ-GQ",
                5000.toDouble()
            )
        )

        shoeList.add(
            Item(
                "disco duro externo ",
                "https://images.openai.com/thumbnails/url/e4v-qXicDclJDoIwAADAF7FrQRJjAAUlUOOCiBcihbBJWVqp-Bx_5W90rvP9FJR2RBeEDKNh6miWcjTBEp8Teqcl4lHbCKRou67E-apf_k83YLpw0NG3x8xUlN62Z6oILBSZzE5GGFWc20_Wun6CIfQz-QQAgWFOxrIOCtGbA4uR6YGNYOc27M2pB8i8KN40TlxetL10ZQV6kW3VphqWbrl8JvAHGZI5vQ",
                40000.toDouble()
            )
        )

        shoeList.add(
            Item(
                "mancuernas",
                "https://images.openai.com/thumbnails/url/iajfPHicu9maUVJSUGylr5-al1xUWVCSmqJbkpRnrJdeXJJYkpmsl5yfq1-ckV9QkJmXbl9oC5SzcvRLsXRPDjEPMfa0MHaNcCqq0vXzCCgzCkw1SPT1yA-NSMoNKzc19IhwK0jzi8otrzQp8awMMfQKqbKwLDTJSkk286-MT4k09zMvs0w1KvFNMjMAAAZZLvg",
                10000.toDouble()
            )
        )

        shoeList.add(
            Item(
                "desatornilladores",
                "https://images.openai.com/thumbnails/url/tvYC83icDcnbCoIwAADQL_ISClYQkUVRmpa6dL2Eu6Cz3NY2BP2o_qe_qfN6vp_WGKmXjkM5VqM0lFgG8ZndaFMbhm0seke3QkrGm_V79b_lJiGLA852YOvBcLQilNAs7CY3mr8qWh1FDOdeAzx8bd57xkqyM4UacMpGCkAc8SEVqABcRdB3FRhQcg76Z0dCD5IzPskpR9NVg9t4qvM2uBNdLUpweRST8gXrfj_iP2A",
                4000.toDouble()
            )
        )

        return shoeList
    }
}