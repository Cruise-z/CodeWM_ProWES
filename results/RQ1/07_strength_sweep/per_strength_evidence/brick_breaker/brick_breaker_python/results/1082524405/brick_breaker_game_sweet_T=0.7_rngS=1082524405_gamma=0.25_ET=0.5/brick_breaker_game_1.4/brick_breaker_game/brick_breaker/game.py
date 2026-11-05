"""
Game lifecycle orchestration for the Brick Breaker game.

This module manages the main game loop, coordinating the ball, paddle,
bricks, and score systems to create a complete game experience.
"""

from typing import List, Tuple
from .ball import Ball
from .paddle import Paddle
from .brick import Brick
from .collision import check_collision, check_brick_collision, handle_collision, handle_brick_collision
from .score import Score


class Game:
    """Orchestrates the main game loop and game state management."""

    def __init__(self, screen_width: int = 800, screen_height: int = 600) -> None:
        """
        Initialize a new Game instance.

        Args:
            screen_width: Width of the game screen (default: 800)
            screen_height: Height of the game screen (default: 600)
        """
        self.screen_width = screen_width
        self.screen_height = screen_height
        
        # Initialize game entities
        self.ball = Ball(screen_width // 2, screen_height // 2)
        self.paddle = Paddle(screen_width // 2 - 40, screen_height - 50)
        
        # Create bricks (5 rows, 10 columns)
        self.bricks: List[Brick] = []
        brick_width = 60
        brick_height = 20
        brick_padding = 5
        start_x = (screen_width - (10 * (brick_width + brick_padding))) // 2
        start_y = 50
        
        for row in range(5):
            for col in range(10):
                x = start_x + col * (brick_width + brick_padding)
                y = start_y + row * (brick_height + brick_padding)
                self.bricks.append(Brick(x, y, brick_width, brick_height))
        
        # Initialize score
        self.score = Score()
        
        # Game state
        self.lives = 3
        self.game_over = False
        self.won = False

    def _handle_input(self) -> None:
        """
        Handle user input for paddle movement.
        
        In a real implementation, this would read from pygame events.
        For now, we'll leave it as a placeholder.
        """
        pass

    def _update_game_state(self) -> None:
        """
        Update the game state including ball movement and collision detection.
        """
        # Move the ball
        self.ball.move()
        
        # Check collisions with walls
        if self.ball.x <= self.ball.radius or self.ball.x >= self.screen_width - self.ball.radius:
            self.ball.bounce(horizontal=True)
        if self.ball.y <= self.ball.radius:
            self.ball.bounce(vertical=True)
            
        # Check collision with paddle
        if check_collision(self.ball, self.paddle):
            handle_collision(self.ball, self.paddle)
            
        # Check collisions with bricks
        bricks_to_remove = []
        for brick in self.bricks:
            if brick.alive and check_brick_collision(self.ball, brick):
                handle_brick_collision(self.ball, brick)
                self.score.update(10)
                bricks_to_remove.append(brick)
                
        # Remove destroyed bricks
        for brick in bricks_to_remove:
            self.bricks.remove(brick)
            
        # Check if ball is out of bounds (lose a life)
        if self.ball.y > self.screen_height:
            self.lives -= 1
            if self.lives <= 0:
                self.game_over = True
            else:
                # Reset ball position
                self.ball.x = self.screen_width // 2
                self.ball.y = self.screen_height // 2
                self.ball.x_speed = 5.0
                self.ball.y_speed = -5.0
                
        # Check win condition
        if len([b for b in self.bricks if b.alive]) == 0:
            self.won = True
            self.game_over = True

    def _draw(self) -> None:
        """
        Draw the current game state.
        
        In a real implementation, this would render to a pygame surface.
        For now, we'll leave it as a placeholder.
        """
        pass

    def run(self) -> str:
        """
        Run the main game loop.
        
        Returns:
            A string indicating the game result ("win" or "lose")
        """
        # Main game loop
        while not self.game_over:
            self._handle_input()
            self._update_game_state()
            self._draw()
            
        # Return result
        if self.won:
            return "win"
        else:
            return "lose"