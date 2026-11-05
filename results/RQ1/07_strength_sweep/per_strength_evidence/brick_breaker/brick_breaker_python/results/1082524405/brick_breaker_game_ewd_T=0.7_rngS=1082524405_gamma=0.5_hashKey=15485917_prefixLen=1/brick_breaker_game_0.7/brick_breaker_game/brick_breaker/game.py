"""
Game lifecycle orchestration for the Brick Breaker game.

This module defines the main Game class that coordinates the game loop,
managing the ball, paddle, bricks, and score throughout the game lifecycle.
"""

from typing import List, Tuple
from .ball import Ball
from .paddle import Paddle
from .brick import Brick
from .collision import check_collision
from .score import Score


class Game:
    """
    Main game class that orchestrates the Brick Breaker game lifecycle.
    
    This class manages the game state, including the ball, paddle, bricks,
    and score, and controls the main game loop.
    """

    def __init__(self, width: float = 800.0, height: float = 600.0):
        """
        Initialize a new Game instance.
        
        Args:
            width: Game window width (default: 800.0)
            height: Game window height (default: 600.0)
        """
        self.width = width
        self.height = height
        
        # Initialize game entities
        self.ball = Ball(x=width / 2, y=height / 2)
        self.paddle = Paddle(x=width / 2 - 50, y=height - 50)
        self.bricks: List[Brick] = []
        self.score = Score()
        
        # Initialize bricks
        self._initialize_bricks()

    def _initialize_bricks(self) -> None:
        """Create and position the bricks at the top of the screen."""
        brick_width = 80.0
        brick_height = 30.0
        brick_padding = 5.0
        rows = 5
        cols = 10
        
        # Start position for the first brick
        start_x = (self.width - (cols * (brick_width + brick_padding) - brick_padding)) / 2
        start_y = 50.0
        
        for row in range(rows):
            for col in range(cols):
                x = start_x + col * (brick_width + brick_padding)
                y = start_y + row * (brick_height + brick_padding)
                # Alternate colors for visual appeal
                points = 10 + row * 5
                self.bricks.append(Brick(x, y, brick_width, brick_height, points))

    def _handle_collisions(self) -> None:
        """Handle all collision detections and responses."""
        # Ball and wall collisions
        ball_rect = self.ball.get_rect()
        
        # Left and right wall collisions
        if ball_rect[0] <= 0 or ball_rect[0] + ball_rect[2] >= self.width:
            self.ball.bounce(horizontal=True)
            
        # Top wall collision
        if ball_rect[1] <= 0:
            self.ball.bounce(vertical=True)
            
        # Bottom wall collision (lose condition)
        if ball_rect[1] + ball_rect[3] >= self.height:
            # In a real game, this would trigger a game over
            # For simplicity, we'll just bounce it
            self.ball.bounce(vertical=True)
            
        # Ball and paddle collision
        paddle_rect = self.paddle.get_rect()
        if check_collision(ball_rect, paddle_rect):
            self.ball.bounce(vertical=True)
            
        # Ball and brick collisions
        for brick in self.bricks:
            if not brick.destroyed:
                brick_rect = brick.get_rect()
                if check_collision(ball_rect, brick_rect):
                    brick.destroy()
                    self.ball.bounce(vertical=True)
                    break  # Only handle one collision per frame for simplicity

    def _update_game_state(self) -> None:
        """Update the game state including positions and score."""
        # Move the ball
        self.ball.move()
        
        # Handle collisions
        self._handle_collisions()
        
        # Update score based on destroyed bricks
        self.score.update(self.bricks)
        
        # Clamp paddle to screen bounds
        self.paddle.clamp_to_bounds(0, self.width - self.paddle.width)

    def run(self) -> str:
        """
        Run the main game loop.
        
        Returns:
            str: A message indicating the game has ended.
        """
        # Simple game loop - in a real implementation this would use pygame
        # and run until game over conditions are met
        running = True
        
        while running:
            # Update game state
            self._update_game_state()
            
            # Check win condition
            if self.score.is_game_won(self.bricks):
                running = False
                
            # In a real game, we would also check for lose conditions here
            # and handle rendering and input events
            
        return "Game ended"