"""
Game lifecycle orchestration for the brick breaker game.

This module defines the main Game class that coordinates the game lifecycle,
managing the ball, paddle, bricks, and score.
"""

from typing import List
from .ball import Ball
from .paddle import Paddle
from .brick import Brick
from .collision import check_collision
from .score import Score


class Game:
    """
    Main game class that orchestrates the brick breaker game lifecycle.
    
    This class manages the game state, including the ball, paddle, bricks,
    and score. It handles the main game loop and coordination between
    different game components.
    """

    def __init__(self, ball_speed: float = 5.0, paddle_speed: float = 8.0):
        """
        Initialize the game with default entities.
        
        Args:
            ball_speed: The base speed of the ball (default: 5.0).
            paddle_speed: The speed of the paddle movement (default: 8.0).
        """
        # Initialize game entities
        self.ball = Ball(400, 300, ball_speed, -ball_speed)
        self.paddle = Paddle(350, 550, 100, 20)
        
        # Create bricks - 10 rows of 10 bricks each
        self.bricks: List[Brick] = []
        brick_width = 75
        brick_height = 20
        brick_padding = 5
        start_x = 50
        start_y = 50
        
        for row in range(10):
            for col in range(10):
                x = start_x + col * (brick_width + brick_padding)
                y = start_y + row * (brick_height + brick_padding)
                # Alternate colors for visual appeal
                color = (255, 0, 0) if row % 2 == 0 else (0, 255, 0)
                self.bricks.append(Brick(x, y, brick_width, brick_height, color))
        
        self.score = Score()
        
        # Game state
        self.running = False

    def run(self) -> None:
        """
        Run the main game loop.
        
        This method starts the game loop and handles the coordination
        between game entities until the game ends.
        """
        self.running = True
        
        while self.running:
            # In a full implementation, this would handle events,
            # update game state, and render the frame
            self._update()
            
            # Check for win condition
            if self.score.is_win(
                sum(1 for brick in self.bricks if brick.destroyed),
                len(self.bricks)
            ):
                self.running = False
                
    def _update(self) -> None:
        """
        Update game state for a single frame.
        
        This method handles movement, collision detection, and score updates.
        """
        # Move the ball
        self.ball.move()
        
        # Check for collisions with paddle
        if check_collision(self.ball, self.paddle):
            self.ball.bounce(vertical=True)
        
        # Check for collisions with bricks
        for brick in self.bricks:
            if not brick.destroyed and check_collision(self.ball, brick):
                brick.destroy()
                self.ball.bounce(vertical=True)
                self.score.update(10)
                break
        
        # Check for collisions with walls (left/right)
        if self.ball.x - self.ball.radius <= 0 or self.ball.x + self.ball.radius >= 800:
            self.ball.bounce(horizontal=True)
        
        # Check for collisions with ceiling
        if self.ball.y - self.ball.radius <= 0:
            self.ball.bounce(vertical=True)
        
        # Check if ball falls below paddle (game over condition)
        if self.ball.y - self.ball.radius > 600:
            self.running = False