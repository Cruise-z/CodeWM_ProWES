"""Game orchestration module for the Brick Breaker game."""

import pygame
from typing import List, Optional
from .ball import Ball
from .paddle import Paddle
from .brick import Brick
from .collision import handle_collision
from .score import Score


class Game:
    """Orchestrates the main game loop and manages game entities."""

    def __init__(self, screen_width: int = 800, screen_height: int = 600) -> None:
        """Initialize the game with default screen size.

        Args:
            screen_width: Width of the game screen
            screen_height: Height of the game screen
        """
        self.screen_width: int = screen_width
        self.screen_height: int = screen_height
        self.ball: Optional[Ball] = None
        self.paddle: Optional[Paddle] = None
        self.bricks: List[Brick] = []
        self.score: Optional[Score] = None
        self.lives: int = 3
        self.running: bool = False
        self.initialize_game()

    def initialize_game(self) -> None:
        """Set up initial game state."""
        # Initialize ball
        self.ball = Ball(
            x=self.screen_width // 2,
            y=self.screen_height // 2,
            dx=5.0,
            dy=-5.0
        )
        
        # Initialize paddle
        self.paddle = Paddle(
            x=self.screen_width // 2 - 40,
            y=self.screen_height - 30,
            width=80,
            height=10
        )
        
        # Initialize bricks
        self.bricks.clear()
        brick_rows = 5
        brick_cols = 10
        brick_width = 75
        brick_height = 20
        brick_padding = 5
        start_x = (self.screen_width - (brick_cols * (brick_width + brick_padding))) // 2
        start_y = 50
        
        for row in range(brick_rows):
            for col in range(brick_cols):
                x = start_x + col * (brick_width + brick_padding)
                y = start_y + row * (brick_height + brick_padding)
                self.bricks.append(Brick(x, y, brick_width, brick_height))
        
        # Initialize score
        self.score = Score()

    def handle_events(self) -> None:
        """Process input events."""
        for event in pygame.event.get():
            if event.type == pygame.QUIT:
                self.running = False

    def update(self) -> None:
        """Update game state."""
        if not self.running:
            return
            
        # Move the ball
        self.ball.move()
        
        # Keep paddle in bounds
        self.paddle.keep_in_bounds(self.screen_width)
        
        # Handle collisions
        # Check collision with paddle
        handle_collision(self.ball, self.paddle)
        
        # Check collision with bricks
        for brick in self.bricks:
            if brick.exists:
                handle_collision(self.ball, self.paddle, brick)
                if not brick.exists:
                    self.score.update(10)
        
        # Check if ball goes below paddle (lose a life)
        if self.ball.y > self.screen_height:
            self.lives -= 1
            if self.lives <= 0:
                self.running = False
            else:
                # Reset ball position
                self.ball.x = self.screen_width // 2
                self.ball.y = self.screen_height // 2
                self.ball.dx = 5.0
                self.ball.dy = -5.0
        
        # Check win condition
        bricks_destroyed = sum(1 for brick in self.bricks if not brick.exists)
        if self.score.is_win(bricks_destroyed, len(self.bricks)):
            self.running = False

    def run(self) -> None:
        """Run the main game loop."""
        pygame.init()
        screen = pygame.display.set_mode((self.screen_width, self.screen_height))
        pygame.display.set_caption("Brick Breaker")
        clock = pygame.time.Clock()
        
        self.running = True
        while self.running:
            self.handle_events()
            self.update()
            
            # Drawing code would go here in a full implementation
            # For now we'll just tick the clock
            clock.tick(60)
            
        pygame.quit()