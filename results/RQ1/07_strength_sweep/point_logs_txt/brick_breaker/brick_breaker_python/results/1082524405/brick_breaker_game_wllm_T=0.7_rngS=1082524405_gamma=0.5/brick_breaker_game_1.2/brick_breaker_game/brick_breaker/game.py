"""
Game lifecycle orchestration for the Brick Breaker game.

This module manages the main game loop, coordinating the ball, paddle,
bricks, and score systems to create a complete game experience.
"""

from typing import List, Tuple
from .ball import Ball
from .paddle import Paddle
from .brick import Brick
from .collision import check_paddle_collision, check_brick_collision
from .score import Score


class Game:
    """
    Main game controller that orchestrates the Brick Breaker gameplay.
    
    This class manages the game state, updates all game entities,
    handles collisions, and determines game outcomes.
    """

    def __init__(self, 
                 ball_start_x: float = 400.0, 
                 ball_start_y: float = 300.0,
                 paddle_start_x: float = 360.0,
                 paddle_start_y: float = 550.0,
                 brick_rows: int = 5,
                 brick_cols: int = 10) -> None:
        """
        Initialize the game with default parameters.
        
        Args:
            ball_start_x: Starting x-coordinate for the ball
            ball_start_y: Starting y-coordinate for the ball
            paddle_start_x: Starting x-coordinate for the paddle
            paddle_start_y: Starting y-coordinate for the paddle
            brick_rows: Number of rows of bricks
            brick_cols: Number of columns of bricks
        """
        # Initialize game entities
        self.ball = Ball(ball_start_x, ball_start_y)
        self.paddle = Paddle(paddle_start_x, paddle_start_y)
        
        # Create bricks grid
        self.bricks: List[Brick] = []
        brick_width = 60.0
        brick_height = 20.0
        brick_padding = 5.0
        start_x = 50.0
        start_y = 50.0
        
        for row in range(brick_rows):
            for col in range(brick_cols):
                x = start_x + col * (brick_width + brick_padding)
                y = start_y + row * (brick_height + brick_padding)
                self.bricks.append(Brick(x, y, brick_width, brick_height))
        
        # Initialize score
        self.score = Score()
        
        # Game state
        self.running = False
        self.game_over = False
        self.win = False
        self.ball_lives = 3

    def run(self) -> None:
        """
        Run the main game loop.
        
        This method controls the game execution flow, updating
        game state and handling events until the game ends.
        """
        self.running = True
        self.game_over = False
        self.win = False
        
        while self.running and not self.game_over:
            self._update()
            self._handle_collisions()
            
            # Check win condition
            if self.score.is_win(
                len([b for b in self.bricks if not b.exists]),
                len(self.bricks)
            ):
                self.win = True
                self.running = False
                
            # Check loss condition
            if self.ball_lives <= 0:
                self.game_over = True
                self.running = False

    def _update(self) -> None:
        """
        Update all game entities.
        
        Moves the ball and checks for boundary collisions.
        """
        # Move the ball
        self.ball.move()
        
        # Check ball boundary collisions
        self._check_ball_boundaries()

    def _check_ball_boundaries(self) -> None:
        """
        Handle ball collisions with screen boundaries.
        
        Reverses ball direction when hitting walls or ceiling.
        Decrements lives when ball hits the bottom.
        """
        # Screen boundaries (assuming 800x600 window)
        screen_width = 800.0
        screen_height = 600.0
        
        # Left and right wall collisions
        if self.ball.x - self.ball.radius <= 0 or self.ball.x + self.ball.radius >= screen_width:
            self.ball.bounce(horizontal=True)
            
        # Top wall collision
        if self.ball.y - self.ball.radius <= 0:
            self.ball.bounce(vertical=True)
            
        # Bottom boundary (lose a life)
        if self.ball.y + self.ball.radius >= screen_height:
            self.ball_lives -= 1
            # Reset ball position
            self.ball.x = 400.0
            self.ball.y = 300.0
            self.ball.dx = 5.0
            self.ball.dy = -5.0

    def _handle_collisions(self) -> None:
        """
        Process all collision detections and responses.
        
        Checks collisions between ball and paddle, ball and bricks,
        and updates game state accordingly.
        """
        # Check paddle collision
        if check_paddle_collision(self.ball, self.paddle):
            self.ball.bounce(vertical=True)
            
        # Check brick collisions
        for brick in self.bricks:
            if brick.exists and check_brick_collision(self.ball, brick):
                brick.destroy()
                self.ball.bounce(vertical=True)
                self.score.update(10)
                break  # Only handle one collision per frame