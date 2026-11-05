"""
Game lifecycle orchestration for the Brick Breaker game.

This module manages the main game loop, coordinates game entities,
and implements the core game logic including collision handling
and score management.
"""

from typing import List, Tuple
from .ball import Ball
from .paddle import Paddle
from .brick import Brick
from .collision import check_collision
from .score import Score


class Game:
    """Orchestrates the Brick Breaker game lifecycle and core logic."""

    def __init__(self, screen_width: float = 800.0, screen_height: float = 600.0) -> None:
        """
        Initialize the game with default screen dimensions and entities.

        Args:
            screen_width: Width of the game screen (default: 800.0)
            screen_height: Height of the game screen (default: 600.0)
        """
        self.screen_width: float = screen_width
        self.screen_height: float = screen_height
        
        # Initialize game entities
        self.ball: Ball = Ball(screen_width / 2, screen_height - 50)
        self.paddle: Paddle = Paddle(screen_width / 2 - 40, screen_height - 20)
        
        # Create bricks (5 rows, 10 columns)
        self.bricks: List[Brick] = []
        brick_width: float = 60.0
        brick_height: float = 20.0
        brick_padding: float = 5.0
        start_x: float = (screen_width - (10 * (brick_width + brick_padding))) / 2
        start_y: float = 50.0
        
        for row in range(5):
            for col in range(10):
                x: float = start_x + col * (brick_width + brick_padding)
                y: float = start_y + row * (brick_height + brick_padding)
                self.bricks.append(Brick(x, y, brick_width, brick_height))
        
        # Initialize score
        self.score: Score = Score()
        self.score.set_max_bricks(len(self.bricks))

    def run(self) -> None:
        """
        Run the main game loop.
        
        This method orchestrates the game lifecycle including
        input processing, updating game state, and rendering.
        """
        # Game loop
        running: bool = True
        while running:
            # Process input (in a real implementation, this would handle pygame events)
            # For now, we'll simulate movement
            
            # Update ball position
            self.ball.move()
            
            # Handle wall collisions
            self._handle_wall_collisions()
            
            # Handle paddle collision
            if check_collision(self.ball, self.paddle):
                self.ball.bounce(self.paddle)
            
            # Handle brick collisions
            self._handle_brick_collisions()
            
            # Check win condition
            if self.score.is_win():
                print("Congratulations! You won!")
                running = False
            
            # In a real implementation, this would check for loss conditions
            # and handle rendering

    def _handle_wall_collisions(self) -> None:
        """
        Handle collisions with screen walls.
        
        Reverses ball direction when it hits the left, right, or top walls.
        """
        # Left wall
        if self.ball.x - self.ball.radius <= 0:
            self.ball.x = self.ball.radius
            self.ball.dx = -self.ball.dx
        
        # Right wall
        if self.ball.x + self.ball.radius >= self.screen_width:
            self.ball.x = self.screen_width - self.ball.radius
            self.ball.dx = -self.ball.dx
        
        # Top wall
        if self.ball.y - self.ball.radius <= 0:
            self.ball.y = self.ball.radius
            self.ball.dy = -self.ball.dy

    def _handle_brick_collisions(self) -> None:
        """
        Handle collisions between the ball and bricks.
        
        Removes destroyed bricks and updates the score.
        """
        # Check each brick for collision
        for brick in self.bricks[:]:  # Iterate over a copy to safely remove items
            if brick.alive and check_collision(self.ball, brick):
                # Destroy the brick
                brick.destroy()
                
                # Update score
                self.score.update(10)
                self.score.increment_bricks_destroyed()
                
                # Bounce the ball
                self.ball.bounce(brick)
                
                # Remove brick from list
                self.bricks.remove(brick)
                break  # Only handle one collision per frame for simplicity