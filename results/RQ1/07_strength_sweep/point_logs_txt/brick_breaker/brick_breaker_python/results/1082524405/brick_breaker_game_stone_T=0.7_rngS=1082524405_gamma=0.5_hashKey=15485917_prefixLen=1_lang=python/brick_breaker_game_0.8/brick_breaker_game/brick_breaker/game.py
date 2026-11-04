"""
Game lifecycle orchestration for the Brick Breaker game.

This module coordinates the game's main loop, entity updates,
and game state management.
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
    
    This class manages the game loop, updates all game entities,
    handles collisions, and determines game state changes.
    """

    def __init__(self, screen_width: float = 800.0, screen_height: float = 600.0):
        """
        Initialize the game with default settings.
        
        Args:
            screen_width (float): Width of the game screen, defaults to 800.0
            screen_height (float): Height of the game screen, defaults to 600.0
        """
        self.screen_width = screen_width
        self.screen_height = screen_height
        
        # Initialize game entities
        self.ball = Ball(screen_width / 2, screen_height / 2)
        self.paddle = Paddle(screen_width / 2 - 40, screen_height - 30)
        self.bricks: List[Brick] = []
        self.score = Score()
        
        # Set up paddle bounds
        self.paddle.set_bounds(0, screen_width - self.paddle.width)
        
        # Initialize bricks
        self._initialize_bricks()
        
        # Game state
        self.lives = 3
        self.running = False
        
    def _initialize_bricks(self) -> None:
        """
        Create and position the bricks at the top of the screen.
        """
        brick_width = 75.0
        brick_height = 20.0
        brick_padding = 5.0
        rows = 5
        cols = 10
        
        # Start position for the first brick
        start_x = (self.screen_width - (cols * (brick_width + brick_padding))) / 2
        start_y = 50.0
        
        for row in range(rows):
            for col in range(cols):
                x = start_x + col * (brick_width + brick_padding)
                y = start_y + row * (brick_height + brick_padding)
                self.bricks.append(Brick(x, y, brick_width, brick_height))
                
    def run(self) -> None:
        """
        Run the main game loop.
        
        This method initializes the game state and continuously updates
        the game entities until the game ends.
        """
        self.running = True
        self._reset_ball_position()
        
        while self.running:
            self._update()
            self._handle_collisions()
            
            # Check win condition
            if self.score.is_win(len(self.bricks)):
                break
                
            # Check loss condition
            if self.lives <= 0:
                break
                
    def _update(self) -> None:
        """
        Update all game entities.
        
        Moves the ball and paddle, then constrains the paddle to screen bounds.
        """
        self.ball.move()
        self.paddle.constrain_to_bounds()
        
    def _handle_collisions(self) -> None:
        """
        Handle all collision detections and responses.
        
        Checks collisions between the ball and various game elements,
        updating positions, scores, and game state accordingly.
        """
        # Ball and wall collisions
        self._handle_wall_collisions()
        
        # Ball and paddle collision
        if check_collision(self.ball.get_rect(), self.paddle.get_rect()):
            self.ball.bounce(vertical=True)
            
        # Ball and brick collisions
        for brick in self.bricks:
            if not brick.is_destroyed() and check_collision(
                self.ball.get_rect(), brick.get_rect()
            ):
                brick.destroy()
                self.score.update(10)
                self.ball.bounce(vertical=True)
                break  # Only handle one collision per frame
                
        # Ball and bottom boundary (lose life)
        if self.ball.y > self.screen_height:
            self.lives -= 1
            self._reset_ball_position()
            
    def _handle_wall_collisions(self) -> None:
        """
        Handle collisions with screen boundaries.
        
        Reverses ball direction when it hits the left, right, or top walls.
        """
        # Left and right walls
        if self.ball.x - self.ball.radius <= 0 or self.ball.x + self.ball.radius >= self.screen_width:
            self.ball.bounce(horizontal=True)
            
        # Top wall
        if self.ball.y - self.ball.radius <= 0:
            self.ball.bounce(vertical=True)
            
    def _reset_ball_position(self) -> None:
        """
        Reset the ball to the center of the screen.
        """
        self.ball.reset_position(self.screen_width / 2, self.screen_height / 2)
        # Set initial ball velocity
        self.ball.dx = 3.0
        self.ball.dy = -3.0