package com.autobots.automanager.entidades;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import javax.persistence.CascadeType;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.OneToMany;
import javax.persistence.OneToOne;

import lombok.Data;

@Data
@Entity
public class Cliente {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	@Column
	private String nome;
	@Column
	private String nomeSocial;
	@Column
	private Date dataNascimento;
	@Column
	private Date dataCadastro;
	@OneToMany(orphanRemoval = true, cascade = CascadeType.ALL)
	private List<Documento> documentos = new ArrayList<>();
	@OneToOne(cascade = CascadeType.ALL, orphanRemoval = true)
	private Endereco endereco;
	@OneToMany(orphanRemoval = true, cascade = CascadeType.ALL)
	private List<Telefone> telefones = new ArrayList<>();

}

//      __                                                      
//     /  l                                                     
//   .'   :               __.....__..._  ____                   
//  /  /   \          _.-" $$SSSSSS$$SSSSSSSSSp.                
// (`-: .qqp:    .--.'  .p.S$$$$SSSSS$$$$$$$$SSSSp.             
//  """yS$SSSb,.'.g._\.SSSSS^^""       `S""^^$$$SSSb.           
//    :SS$S$$$$SSSSS^"""-. _.            `.   "^$$$SSb._.._     
//    SSS$$S$$SSP^/       `.               \     "^$SSS$$SSb.   
//    :SSSS$SP^" :          \  `-.          `-      "^TSS$$SSb  
//     $$$$S'    ;          db               ."        TSSSSSS$,
//     :$$P      ;$b        $ ;    (        /   .-"   .S$$$$$$$;
//       ;-"     :$ ^s.    d' $           .g. .'    .SSdSSSS$P" 
//      /     .-  T.  `b. 't._$ .- / __.-j$'.'   .sSSSdP^^^'    
//     /  /      `,T._.dP   "":'  /-"   .'       TSSP'          
//    :  :         ,\""       ; .'    .'      .-""              
//   _J  ;         ; `.      /.'    _/    \.-"                  
//  /  "-:        /"--.b-..-'     .'       ;                    
// /     /  ""-..'            .--'.-'/  ,  :                    
//:S.   :     dS$ bug         `-i" ,',_:  _ \                   
//:S$b  '._  dS$;             .'.-"; ; ; j `.l                  
// TS$b          "-._         `"  :_/ :_/                       
//  `T$b             "-._                                       
//    :S$p._             "-.                                    
//     `TSSS$ "-.     )     `.                                  
//        ""^--""^-. :        \                                 
//                  ";         \                                
//                  :           `._                             
//                  ; /    \ `._   ""---.                       
//                 / /   _      `.--.__.'                       
//                : :   / ;  :".  \                             
//                ; ;  :  :  ;  `. `.                           
//               /  ;  :   ; :    `. `.                         
//              /  /:  ;   :  ;     "-'                         
//             :_.' ;  ;    ; :                                 
//                 /  /     :_l                                 
//                `-'
