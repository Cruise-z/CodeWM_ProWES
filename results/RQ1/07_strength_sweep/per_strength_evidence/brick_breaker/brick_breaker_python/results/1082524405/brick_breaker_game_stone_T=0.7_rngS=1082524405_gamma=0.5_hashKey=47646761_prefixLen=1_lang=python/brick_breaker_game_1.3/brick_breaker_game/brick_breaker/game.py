"""
Game lifecycle orchestration for the Brick Breaker game.

This module manages the main game loop, coordinates game entities,
and handles the overall game state and flow.
"""

from typing import List, Optional
from .ball import Ball
from .paddle import Paddle
from .brick import Brick
from .collision import check_collision, ball_paddle_collision, ball_wall_collision
from .score import Score


class Game:
    """
    Main game class that orchestrates the Brick Breaker game lifecycle.
    
    This class manages the game loop, updates game state, handles
    collisions, and controls the overall flow of the game.
    """

    def __init__(self, screen_width: float = 800.0, screen_height: float = 600.0):
        """
        Initialize the game with default settings.
        
        Args:
            screen_width: Width of the game screen (default: 800.0)
            screen_height: Height of the game screen (default: 600.0)
        """
        self.screen_width: float = screen_width
        self.screen_height: float = screen_height
        
        # Initialize game entities
        self.ball: Ball = Ball(screen_width / 2, screen_height / 2)
        self.paddle: Paddle = Paddle(
            screen_width / 2 - 50.0,
            screen_height - 30.0
        )
        
        # Create bricks grid
        self.bricks: List[Brick] = []
        self._create_bricks()
        
        # Initialize score tracking
        self.score: Score = Score()
        
        # Game state
        self.running: bool = False

    def _create_bricks(self) -> None:
        """Create a grid of bricks at the top of the screen."""
        brick_width = 50.0
        brick_height = 20.0
        brick_padding = 5.0
        rows = 5
        cols = 10
        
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
        
        This method continuously updates the game state, handles input,
        checks for collisions, and renders the game until the game ends.
        """
        self.running = True
        
        while self.running and not self.score.game_over and not self.score.win:
            self._update()
            self._handle_collisions()
            
            # In a real implementation, this would handle rendering
            # For now, we'll just simulate the game loop
            
        # Game ended - determine outcome
        if self.score.win:
            print("Congratulations! You won!")
        elif self.score.game_over:
            print("Game Over! Try again.")

    def _update(self) -> None:
        """
        Update game state for one frame.
        
        This includes moving the ball and paddle, and checking for
        game over conditions.
        """
        # Move the ball
        self.ball.move()
        
        # Move the paddle (in a real implementation, this would respond to input)
        # For testing purposes, we'll keep it static
        
        # Check wall collisions
        collisions = ball_wall_collision(
            self.ball, 
            self.screen_width, 
            self.screen_height
        )
        
        # Handle wall collisions
        if 'left' in collisions or 'right' in collisions:
            self.ball.bounce('horizontal')
        if 'top' in collisions:
            self.ball.bounce('vertical')
        if 'bottom' in collisions:
            self.score.lose_life()
            # Reset ball position
            self.ball.x = self.screen_width / 2
            self.ball.y = self.screen_height / 2
            self.ball.dx = 5.0
            self.ball.dy = -5.0

    def _handle_collisions(self) -> None:
        """
        Check and handle collisions between game entities.
        """
        # Check ball-paddle collision
        if ball_paddle_collision(self.ball, self.paddle):
            self.ball.bounce('vertical')
        
        # Check ball-brick collisions
        for brick in self.bricks:
            if not brick.destroyed and check_collision(self.ball, brick):
                brick.destroy()
                self.ball.bounce('vertical')
                self.score.update(10)
                
        # Check win condition
        destroyed_bricks = sum(1 for brick in self.bricks if brick.destroyed)
        self.score.check_win_condition(destroyed_bricks, len(self.bricks))