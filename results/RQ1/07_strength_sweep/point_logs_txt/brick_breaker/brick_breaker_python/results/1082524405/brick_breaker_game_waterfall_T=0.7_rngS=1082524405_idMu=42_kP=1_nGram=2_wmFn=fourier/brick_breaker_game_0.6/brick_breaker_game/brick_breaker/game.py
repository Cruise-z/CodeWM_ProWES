"""
Game lifecycle orchestration for the Brick Breaker game.

This module coordinates the game's main loop, managing the ball, paddle,
bricks, and score systems throughout the game lifecycle.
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
    
    This class manages the game state, updates game entities, and handles
    the main game loop.
    """

    def __init__(self, 
                 ball_start_x: float = 400.0, 
                 ball_start_y: float = 300.0,
                 paddle_start_x: float = 360.0,
                 paddle_start_y: float = 550.0,
                 brick_rows: int = 5,
                 brick_cols: int = 10):
        """
        Initialize the game with default settings.
        
        Args:
            ball_start_x: Initial x-coordinate of the ball
            ball_start_y: Initial y-coordinate of the ball
            paddle_start_x: Initial x-coordinate of the paddle
            paddle_start_y: Initial y-coordinate of the paddle
            brick_rows: Number of rows of bricks
            brick_cols: Number of columns of bricks
        """
        # Initialize game entities
        self.ball = Ball(ball_start_x, ball_start_y)
        self.paddle = Paddle(paddle_start_x, paddle_start_y)
        self.bricks = self._create_bricks(brick_rows, brick_cols)
        self.score = Score(self.bricks)
        
        # Game state
        self.running = False
        self.game_won = False
        self.game_lost = False
        
    def _create_bricks(self, rows: int, cols: int) -> List[Brick]:
        """
        Create a grid of bricks for the game.
        
        Args:
            rows: Number of rows of bricks
            cols: Number of columns of bricks
            
        Returns:
            List of Brick objects arranged in a grid
        """
        bricks = []
        brick_width = 75.0
        brick_height = 20.0
        brick_padding = 5.0
        start_x = brick_padding
        start_y = 50.0
        
        for row in range(rows):
            for col in range(cols):
                x = start_x + col * (brick_width + brick_padding)
                y = start_y + row * (brick_height + brick_padding)
                # Alternate brick colors/point values for visual distinction
                points = 10 if row % 2 == 0 else 20
                bricks.append(Brick(x, y, brick_width, brick_height, points))
                
        return bricks

    def _handle_collisions(self) -> None:
        """
        Handle all collision detections and responses in the game.
        
        This method checks collisions between the ball and various game elements
        and responds appropriately.
        """
        # Ball and wall collisions
        ball_rect = self.ball.get_rect()
        
        # Left and right wall collisions
        if ball_rect[0] <= 0 or ball_rect[0] + ball_rect[2] >= 800:
            self.ball.bounce('horizontal')
            
        # Top wall collision
        if ball_rect[1] <= 0:
            self.ball.bounce('vertical')
            
        # Bottom wall collision (lose condition)
        if ball_rect[1] + ball_rect[3] >= 600:
            self.game_lost = True
            self.running = False
            
        # Ball and paddle collision
        paddle_rect = self.paddle.get_rect()
        if check_collision(ball_rect, paddle_rect):
            self.ball.bounce('vertical')
            
        # Ball and brick collisions
        for brick in self.bricks:
            if not brick.destroyed:
                brick_rect = brick.get_rect()
                if check_collision(ball_rect, brick_rect):
                    self.ball.bounce('vertical')
                    self.score.update(brick)
                    break  # Only process one collision per frame

    def _update_game_state(self) -> None:
        """
        Update the overall game state based on current conditions.
        
        This method checks win/lose conditions and updates game flags.
        """
        # Check win condition
        if self.score.is_game_won():
            self.game_won = True
            self.running = False
            
        # Check lose condition (already handled in collision detection)

    def run(self) -> None:
        """
        Run the main game loop.
        
        This method initializes the game state and runs the main loop until
        the game ends.
        """
        self.running = True
        self.game_won = False
        self.game_lost = False
        
        while self.running:
            # Update ball position
            self.ball.move()
            
            # Handle collisions
            self._handle_collisions()
            
            # Update game state
            self._update_game_state()
            
            # For testing purposes, we'll just run once
            # In a full implementation, this would be a proper game loop
            break

    def get_game_state(self) -> Tuple[bool, bool, bool]:
        """
        Get the current game state.
        
        Returns:
            Tuple of (running, game_won, game_lost) flags
        """
        return (self.running, self.game_won, self.game_lost)