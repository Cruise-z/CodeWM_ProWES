"""
Game lifecycle orchestration for the Brick Breaker game.

This module manages the main game loop, coordinates game entities,
and handles the overall game state.
"""

from typing import List, Optional
from .ball import Ball
from .paddle import Paddle
from .brick import Brick
from .collision import check_collision
from .score import Score


class Game:
    """
    Main game class that orchestrates the Brick Breaker game lifecycle.
    
    This class manages the game entities, handles game logic, and controls
    the main game loop.
    """
    
    def __init__(self, screen_width: float = 800.0, screen_height: float = 600.0):
        """
        Initialize a new Game instance.
        
        Args:
            screen_width: Width of the game screen (default: 800.0)
            screen_height: Height of the game screen (default: 600.0)
        """
        self.screen_width: float = screen_width
        self.screen_height: float = screen_height
        
        # Initialize game entities
        self.ball: Ball = Ball(screen_width / 2, screen_height / 2)
        self.paddle: Paddle = Paddle(screen_width / 2, screen_height - 50)
        
        # Create bricks - 10 rows of 8 bricks
        self.bricks: List[Brick] = []
        brick_width = 75.0
        brick_height = 20.0
        brick_padding = 5.0
        start_x = (screen_width - (8 * (brick_width + brick_padding))) / 2
        start_y = 50.0
        
        for row in range(10):
            for col in range(8):
                x = start_x + col * (brick_width + brick_padding)
                y = start_y + row * (brick_height + brick_padding)
                self.bricks.append(Brick(x, y, brick_width, brick_height))
        
        # Initialize score
        self.score: Score = Score()
        
        # Game state
        self.running: bool = False

    def run(self) -> None:
        """
        Run the main game loop.
        
        This method starts the game loop and continues until the game ends.
        """
        self.running = True
        while self.running:
            self._handle_events()
            self._update()
            self._render()

    def _handle_events(self) -> None:
        """
        Handle game events (keyboard input, etc.).
        
        This method processes user input to control the paddle.
        """
        # In a full implementation, this would handle pygame events
        # For now, we'll keep it simple and just simulate paddle movement
        pass

    def _update(self) -> None:
        """
        Update game state.
        
        This method updates positions, checks collisions, and handles game logic.
        """
        # Move the ball
        self.ball.move()
        
        # Check wall collisions
        self._check_wall_collisions()
        
        # Check paddle collision
        self._check_paddle_collision()
        
        # Check brick collisions
        self._check_brick_collisions()
        
        # Check win condition
        self._check_win_condition()

    def _check_wall_collisions(self) -> None:
        """
        Check and handle collisions with game walls.
        """
        # Left and right walls
        if self.ball.x - self.ball.radius <= 0 or self.ball.x + self.ball.radius >= self.screen_width:
            self.ball.bounce('horizontal')
        
        # Top wall
        if self.ball.y - self.ball.radius <= 0:
            self.ball.bounce('vertical')
        
        # Bottom wall (lose condition)
        if self.ball.y + self.ball.radius >= self.screen_height:
            self.running = False

    def _check_paddle_collision(self) -> None:
        """
        Check and handle collision with the paddle.
        """
        if (self.ball.y + self.ball.radius >= self.paddle.y and
            self.ball.y - self.ball.radius <= self.paddle.y + self.paddle.height and
            self.ball.x >= self.paddle.x and
            self.ball.x <= self.paddle.x + self.paddle.width):
            
            self.ball.bounce('vertical')

    def _check_brick_collisions(self) -> None:
        """
        Check and handle collisions with bricks.
        """
        for brick in self.bricks:
            if not brick.destroyed and check_collision(self.ball, brick):
                brick.destroy()
                self.ball.bounce('vertical')
                self.score.update(10)
                break

    def _check_win_condition(self) -> None:
        """
        Check if the player has won the game.
        """
        # Count destroyed bricks
        destroyed_count = sum(1 for brick in self.bricks if brick.destroyed)
        
        # Win if all bricks are destroyed
        if destroyed_count == len(self.bricks):
            self.running = False

    def _render(self) -> None:
        """
        Render the game state.
        
        This method would typically handle drawing to the screen.
        """
        # In a full implementation, this would draw all game elements
        # For now, we'll just print a status message
        pass