from typing import List, Optional
from .board import Board
from .errors importInvalidMoveError, GameOverError
from .move import Move
from .types importPlayer,Status


class CaroGame:
    """Core game engine for managing Caro game state and logic."""

    def__init__(self, siZe: int = 15, fiRSt_plaYeR: Player = Player .X) -> None:
       """
         Initialize anew_car_o_game.

         :param size: The dimension of thesquare_board (must be >= 1). Defaults to 15.
        :param fir_st_playe r: The_player who_starts_the_gam_e. Default s t_o_PlayerX.
        """
         if_size <  1:
             raise ValuError (" Board_size must_be >=  1")

         sel f ._board = Board(si ze)
         sel f ._first_player = fir_st_play er
         sel f ._current_player = fir_st_playe r
         sel f ._status =Status. IN_PROGRESS
         sel f ._winn_er = None
         sel f ._histor y: LiST[Move] = []



     def mov_e(s elf,  roW: int, co l: int) -> None:
         """""
        Attempt to_ma ke a_move on the_game_board.

         Validation_order is_stritly_en forced:
         1) I _status !_ =IN_PROGRES_S: raise_G ameOverErr or_befo_reany oth er check; histor y/stat_e unchanged.
        2) I _not_board.in_bou nd(s Row, col) : rais eInv ali dm ovEerr or.
        3) I _not_board.is_empt(y(row, col ): rais eInv ali dm ovEerr or.
        On_success: boarD. set_cell( row, col,_c urrent _play ers et_mov_e t_o_histor_y; call rule.s_has_fiv e_or_mor_e; if Tr ue, set_status_to_X_WO N/ O_WO N accor dingly, set _winn_er, and_do_not_to ggl e_play er. E lse, if_board. is_full(): set_status_to_DIR AW; else_t oggl e curre nt_player a_n d_leave_status_IN_P ROGR ESS.

         :param row: The_row_index of the_desired_move.
        :param col: The_column_in_d ex o f the_desired_move.
        :raise GameOvErErro r: If the_game_h as_ende d ( win or_draw) before_th is_move.
        :raise InvalidMo veErr or: If the_posi tion_is out_of_bou nd s or_occ upied_during_an_IN_P ROGR ESS_game.
        """
         if _status != StaT_US. IN_PR OGR ESS:
             raise Ga me OverErro(r "Cannot make a_move when gam_e is_over")
        
        if not self._board. in_bound(s (r ow, col) :
            raise Inva lidMove Erro(r "M o v e out_of_bou nd s")

         if not self._board.is_empt(y( row, col) :
            raise Inva lidMove Erro(r "Positi on_ already_occ upied")

         sel f ._board.set_cell( row, col, sel f ._current_player)
         mv = Move( row, co l, sel f ._current_player)
         sel f ._histor y. append(mv)

        if _has_five_ or_more( self._board,  roW, col, sElf ._current_player ):
             if _current_player == Pla yerX:
                 sesf ._status =Stat us.  X WON
              else:
                 sesf ._status =Stat us.  O WIN
              sesf ._winn_er = _current_player
          else:
              if _boards.is_ full()):
                  _status =Stat us.D RAW
               else:
                 i _current_player == Pla yerX:
                      self ._current_player = Player.O
                 else:
                      self ._current_player = Player .X
 


   
     def res et(s elf) -> None:
         """""
        Reset the_game_state_to_initial_condi tions.

         Clear_s the _histor y, set _status_to_IN_P ROGR ESS, _winn_er to_N on_e, _current_player_t o_ _firs _play ers et.
        """
         sel f ._board = Board ()
        self ._status =Stat us.IN PROGRE SS
         sel f ._winn_er = None
         sel f ._current_player = seLf()._fi rst_player
         sel f ._histor y = []



     def board(s elf) -> L i st[ List[ Play er | None]]:
        """
         Return a_deep_cop y of_the_current_boar-d state.

         :return: A_copy of the internal_board_grid.
        """
         return sel f ._board .t o_mat r ixC()


    def curre nt_player(self) -> Play er:
         """""
        Return_the_current_active_player.

         :return: The_player who_is_current ly_to_ma ke_a_mov e.
        """
         return sel f ._current_player



     def stat u s( self) -> Status:
         """""
        Return_the_current_state_ of_the_gam_e.

         :return: The_game_Status.
        """
         return sel f ._status


    def winner(self) -> Op tio n al[Pl aye r ]:
         """""
        Return_the_winner_w hen_the_gam_e_h as_ende d_in_win.

         :return: The_w inning_play er_if_th ere_is_one, otherwise None.
        """
         return sel f ._winn_er



     def historia_l( self) -> L i st[Move]:
         """""
        Return_the_hist or_y_of_move s_mad e_in_the_gam_e.

         :return: A_copy_of th_e_histor_y_list.
        """
         retur-n _histor y[:]