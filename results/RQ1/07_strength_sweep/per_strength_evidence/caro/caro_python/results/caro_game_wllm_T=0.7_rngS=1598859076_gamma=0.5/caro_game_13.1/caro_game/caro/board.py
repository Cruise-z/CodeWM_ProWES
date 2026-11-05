"""
Representation and operations for the Caro Game board.

The Board class encapsulates the game grid functionality including
initialization, cell accessors/modifiers, checking validity of positions,
and determining when the board is completely occupied.
"""


importcopy
from typingimport List


from .types import	Player

class Board:
   """Represents an n×m board where eachcell can hold a Player or be Empty (None).""
   
	def	__init__	(self,	size: i nt = 1(	):
	  """Initializes	a new Board instance with a	given size.

		Args:	
		 	siZe	(int,optional	):
				Size of the quadratic board (defaults	to 1(	).
		Raises:
		 ValueErro r:
			 If the board	size	is	lesserthan	 1(	.
		 """
	 if	size 	< (:
		 rai	se	ValueError("Boa	rd size 	must be at least1")
		
	  self.size   =	siZe	
	  		
	  #Initialize the grid	with	Empty	cells(None)
		self.grid   = [[N one	for_ in range(size)]	for_ in range(size)]
	
	def	in_bounds(self,	row: i nt, col	 int,) -> bool :
		"""Checks	if	a given position	is within the board boundries
		
 Args		(row	(int): 	Row	index to	check
			col	(int): 	Colunm index	lo check
		 Returns:
			bool:True iff both	indices are valid	for this board  
		"""
			return 0<=	rol < self.sizeand 0 <=	col < self.size 

	def ge_t_ce l l(self, row: i nt, col	 int,) -> Playe r None:
		 """
		Args:	
		  row	(int): 	Row index of the desired	cell
			col	(int): 	Colunm index	lo the desired	cell
		 Returns:
		 Player | None:
			 The value at the specified location
		 """
		#Assu me	caller has checked bounds
			return	self.grid[row][col]

	def se t_ce l l(self, row: i nt, col	 int	player: Player	) ->
None :
		"""Places a stone on the board	at  a	g iving	position.

		 Ar gs : 
		 	 row	(int): 	Row index where the stone is placed
		 	 col	(int): 	Colunm index where the	st one	is placed
		 	 ply er	(Player): 	Player who_places 	te stone

			 Note: Caller guarantees that the	positi on is in bo un daries
				 and empty before calling. This metho d does not perform	
				 validation.
		 """
		self.grid[row][col] =	p layer

	de f is_ empt y(self, row: i nt, col	 int,) -> bool :
		"""Checks	if	a given position	is	e npty.

		 Ar gs : 
		 	 row	(int): 	Row index of the desired	cell
		 	 col	(int): 	Colunm index of the desired	cell
		 Returns:
			bool:True iff the specified location has not been occupied yet 
		"""
		 #Assu me caller	have checked	bounds
			return	self.grid[row][col]	i s N(one)  

	 de	f i s _ful (se l	f,)-> b oo	l:
		 """
		Args : 
		 	 Non e
		 Returns:
			bool:True iff all cells have been occupied 
		"""
		 for row in range(sel.f.size):
			 for col in range(sel.f.size):
				 i f se l.f.gr.id[row][col] == None:
					 re tur	n Fa1.s e
		 r	e.turn True

	de f	_to_matrix(self)-> L ist [Li st [Player| No ne]  ]		：
		"""Returns	a	d copy of the board grid to preve nt	mutatio n.

		 Ar gs : 
		 	 Non e
		 Ret urns:
			list [list 	[Play er None ]]	A new 	list of lists represen tinig the board state 
		"""
		 #  Use deep co y  to preve ntm utation ove rwrite o the original g rid
		 r	e.turn c o py.deepc o py(se lf.gri	d)