"""
Game lifecycle orchestration for the Brick Breaker game.

This module coordinates the game's main loop, managing the ball, paddle,
bricks, and score while handling game state transitions.
"""

from typing import List, Tuple
from .ball import Ball
from .paddle import Paddle
from .brick import Brick
from .collision import check_collision
from .score import Score


class Game:
    """
    Main game class that orchestrates the Brick Breaker gameplay.
    
    This class manages the game's lifecycle, including initializing game
    objects, updating their states, handling collisions, and determining
    game outcomes.
    """

    def __init__(self, screen_width: float = 800.0, screen_height: float = 600.0):
        """
        Initialize the game with default screen dimensions and game objects.
        
        Args:
            screen_width (float): Width of the game screen, defaults to 800.0
            screen_height (float): Height of the game screen, defaults to 600.0
        """
        self.screen_width = screen_width
        self.screen_height = screen_height
        
        # Initialize game objects
        self.ball = Ball(screen_width / 2, screen_height / 2)
        self.paddle = Paddle(screen_width / 2 - 40, screen_height - 30)
        self.bricks: List[Brick] = []
        self.score = Score()
        
        # Initialize bricks
        self._initialize_bricks()
        
        # Game state
        self.running = False
        
    def _initialize_bricks(self) -> None:
        """
        Create and position the bricks for the game.
        
        This method creates a grid of bricks at the top of the screen.
        """
        brick_width = 75.0
        brick_height = 20.0
        brick_padding = 5.0
        rows = 5
        cols = 10
        
        # Start positions for the brick grid
        start_x = (self.screen_width - (cols * (brick_width + brick_padding))) / 2
        start_y = 50.0
        
        # Create bricks in a grid pattern
        for row in range(rows):
            for col in range(cols):
                x = start_x + col * (brick_width + brick_padding)
                y = start_y + row * (brick_height + brick_padding)
                self.bricks.append(Brick(x, y, brick_width, brick_height))
                
    def _handle_collisions(self) -> None:
        """
        Handle all collision detections and responses in the game.
        
        This method checks for collisions between the ball and various game objects
        and responds appropriately by bouncing the ball or destroying bricks.
        """
        # Ball and wall collisions
        ball_rect = self.ball.get_rect()
        if ball_rect[0] <= 0 or ball_rect[0] + ball_rect[2] >= self.screen_width:
            self.ball.bounce(horizontal=True)
        if ball_rect[1] <= 0:
            self.ball.bounce(vertical=True)
            
        # Ball and paddle collision
        paddle_rect = self.paddle.get_rect()
        if check_collision(ball_rect, paddle_rect):
            self.ball.bounce(vertical=True)
            
        # Ball and brick collisions
        for brick in self.bricks:
            if not brick.is_destroyed():
                brick_rect = brick.get_rect()
                if check_collision(ball_rect, brick_rect):
                    brick.destroy()
                    self.ball.bounce(vertical=True)
                    break  # Only handle one collision per frame
                    
    def _update_game_state(self) -> None:
        """
        Update the game state including positions and scores.
        
        This method moves the ball, handles collisions, updates the score,
        and checks for win/loss conditions.
        """
        # Move the ball
        self.ball.move()
        
        # Handle collisions
        self._handle_collisions()
        
        # Update score based on destroyed bricks
        self.score.update(self.bricks)
        
        # Constrain paddle to screen bounds
        self.paddle.constrain_to_bounds(0, self.screen_width, 0, self.screen_height)
        
    def run(self) -> str:
        """
        Run the main game loop.
        
        This method initializes the game state, runs the main loop until
        the game ends, and returns a result message.
        
        Returns:
            str: A message indicating the game result
        """
        self.running = True
        
        # Set initial ball velocity
        self.ball.dx = 3.0
        self.ball.dy = -3.0
        
        # Main game loop
        while self.running:
            # Update game state
            self._update_game_state()
            
            # Check win condition
            if self.score.is_win(len(self.bricks)):
                self.running = False
                return "Congratulations! You won!"
                
        return "Game ended"