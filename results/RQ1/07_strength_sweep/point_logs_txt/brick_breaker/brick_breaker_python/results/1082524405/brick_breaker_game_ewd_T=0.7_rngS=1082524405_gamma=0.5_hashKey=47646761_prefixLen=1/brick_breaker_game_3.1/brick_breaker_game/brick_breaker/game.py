"""
Game module for the Brick Breaker game.

This module defines the Game class which orchestrates the game lifecycle,
managing the ball, paddle, bricks, and score.
"""

from typing import List, Tuple
from .ball import Ball
from .paddle import Paddle
from .brick import Brick
from .collision import check_collision, resolve_collision
from .score import Score


class Game:
    """
    Represents the main game class for Brick Breaker.
    
    This class manages the game state, including the ball, paddle, bricks,
    and score. It handles the game loop and interactions between game objects.
    """
    
    def __init__(self, screen_width: float = 800.0, screen_height: float = 600.0) -> None:
        """
        Initialize a new Game instance.
        
        Args:
            screen_width: Width of the game screen (default: 800.0)
            screen_height: Height of the game screen (default: 600.0)
        """
        self.screen_width: float = screen_width
        self.screen_height: float = screen_height
        
        # Initialize game objects
        self.ball: Ball = Ball(screen_width / 2, screen_height / 2)
        self.paddle: Paddle = Paddle(screen_width / 2, screen_height - 50)
        
        # Create bricks (5 rows, 10 columns)
        self.bricks: List[Brick] = []
        brick_width = 60.0
        brick_height = 20.0
        brick_padding = 5.0
        start_x = (screen_width - (10 * (brick_width + brick_padding))) / 2
        start_y = 50.0
        
        for row in range(5):
            for col in range(10):
                x = start_x + col * (brick_width + brick_padding)
                y = start_y + row * (brick_height + brick_padding)
                self.bricks.append(Brick(x, y, brick_width, brick_height))
        
        # Initialize score
        self.score: Score = Score()
        
        # Game state
        self.lives: int = 3
        self.game_over: bool = False
        self.game_won: bool = False
    
    def run(self) -> None:
        """
        Run the main game loop.
        
        This method handles the game lifecycle, including input processing,
        game updates, and rendering.
        """
        # In a real implementation, this would contain the pygame game loop
        # For now, we'll just simulate the basic behavior
        
        # Simulate a few game steps
        for _ in range(100):  # Simulate 100 game ticks
            if self.game_over or self.game_won:
                break
                
            # Update ball position
            self.ball.move()
            
            # Check for collisions
            self._handle_collisions()
            
            # Check win/lose conditions
            self._check_game_end_conditions()
    
    def _handle_collisions(self) -> None:
        """
        Handle all collision detections and responses.
        
        Checks for collisions between the ball and various game objects
        and resolves them appropriately.
        """
        # Check collision with walls
        self._handle_wall_collisions()
        
        # Check collision with paddle
        if check_collision(self.ball, self.paddle):
            resolve_collision(self.ball, self.paddle)
        
        # Check collision with bricks
        bricks_to_remove = []
        for brick in self.bricks:
            if brick.exists and check_collision(self.ball, brick):
                resolve_collision(self.ball, brick)
                brick.destroy()
                bricks_to_remove.append(brick)
                self.score.update(10)
        
        # Remove destroyed bricks
        for brick in bricks_to_remove:
            if brick in self.bricks:
                self.bricks.remove(brick)
    
    def _handle_wall_collisions(self) -> None:
        """
        Handle collisions with screen walls.
        
        Makes the ball bounce off the edges of the screen.
        """
        # Left and right walls
        if self.ball.x - self.ball.radius <= 0 or self.ball.x + self.ball.radius >= self.screen_width:
            self.ball.bounce('horizontal')
        
        # Top wall
        if self.ball.y - self.ball.radius <= 0:
            self.ball.bounce('vertical')
        
        # Bottom wall (lose life)
        if self.ball.y + self.ball.radius >= self.screen_height:
            self.lives -= 1
            # Reset ball position
            self.ball.x = self.screen_width / 2
            self.ball.y = self.screen_height / 2
            self.ball.speed_x = 3.0
            self.ball.speed_y = -3.0
    
    def _check_game_end_conditions(self) -> None:
        """
        Check if the game has ended (win or lose).
        
        Updates game state based on win/lose conditions.
        """
        # Check for win condition
        bricks_destroyed = len([b for b in self.bricks if not b.exists])
        if self.score.is_win(bricks_destroyed, len(self.bricks)):
            self.game_won = True
            self.game_over = True
        
        # Check for lose condition
        if self.score.is_lose(self.lives):
            self.game_over = True