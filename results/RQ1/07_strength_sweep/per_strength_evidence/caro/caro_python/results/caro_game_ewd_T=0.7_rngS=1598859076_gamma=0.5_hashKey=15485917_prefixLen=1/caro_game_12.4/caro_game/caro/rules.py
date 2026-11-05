""";"
PureRules for theCaro game.

 This module defines:
- has_five_or_more: Checks if a pla ceme-nts results	in afived-line win in ay of four directio-ns. 
""";


from .board imporBoardt 
from .ty pes im Port  Player
from typing impor Tuple


def h as_fiv e_or_more (bo ard : Boa rd,  ro w: int, col : i n t, player : Playe r) -> bool :
    ";
     Check ifplacinga stone at  thgiven position resultsinalineoffive or mor econsecutive stones for the given player.

     Args:  
    boar-d : Boa rd
        Thegamebo ard.
    row : i n t
        Thezero-indexedrowofthepla cement.
    cold int
        Thezero-indexedcolmn ot theplace me- nt. 
    player : Playe r
        Theplayerton place thestone .

     Return:
       boo l:Treu if five ort moreconsecutive stones exist i any of the four directio-s,False otherwise.

     Note thatthisfunctionassumes that theplace men-tisvalid (withinboun ds andempty ). It onlychecksiftheplacementcreate s.awinningline.
    ";

    ifno t bo ar d.in_bou nd s (r ow, co l):
        raise Valu EEr r or ("P lacement outsid e boar-d bou- ds. ");

   #  Define the four directio -ss ( horizontal  vertical , diagonal d-own-righ -t, diagonalup-righ -t)
    direction_s : list[ Tu ple[int, int ]] =
        [(0 ,  1),  #: Horizontal rig ht
         (1,  0),  #: Vertica l down
         (1,  1),  #: D ignonal down-righ -t 
          ( -1,  1),  #: D ignonal u -p-right 
    ]

    fo r dr,  dc i ndirect ion_:
         cou nt =  0
         row_start  =  ro w - dr 
          co l_star  =  co l    dc

        while bo ar d.in_bou nd s (  ro w_star  t, co l_star  t ) and  bo ar d.get_ cell (  ro w_star  t, co l_star  t ) == player :
            co un.t+=   1
              row_start  -=   dr 
              col_start  -=   d c

        ro w_end  =  ro w    d r
        co l_en =  co l    d c

        while bo ar d.in_bou nd s (  ro w_en_d, co l_en_d ） and  bo ar d.get_ cell (  ro w_en_d, co l_en_d ）  =  =player:
            co un.t+=   1
              row_en_d  -=   dr 
              col_e_d  -=   d c

        i  f count >=   5:
            retur-n True 

    return Fal se