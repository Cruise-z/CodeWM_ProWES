"""
Game lifecycle orchestration for the brick breaker game.

This module manages the main game loop, coordinating the behavior of
the ball, paddle, bricks, and score system.
"""

import pygame
from typing import List, Tuple
from .ball import Ball
from .paddle import Paddle
from .brick import Brick
from .collision import check_collision, check_paddle_collision, check_wall_collision
from .score import Score


class Game:
    """Main game class that orchestrates the brick breaker gameplay."""

    def __init__(self, screen_width: int = 800, screen_height: int = 600):
        """
        Initialize the game with default settings.

        Args:
            screen_width: Width of the game screen
            screen_height: Height of the game screen
        """
        self.screen_width = screen_width
        self.screen_height = screen_height
        self.ball = Ball()
        self.paddle = Paddle()
        self.bricks: List[Brick] = []
        self.score = Score()
        self._running = False
        
        # Initialize bricks
        self._initialize_bricks()

    def _initialize_bricks(self) -> None:
        """Create and position the bricks at the top of the screen."""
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
        
        # Set max points based on number of bricks
        total_points = len(self.bricks) * 10
        self.score.set_max_points(total_points)

    def run(self) -> None:
        """
        Run the main game loop.
        
        Initializes pygame, runs the game cycle until exit, then cleans up.
        """
        pygame.init()
        screen = pygame.display.set_mode((self.screen_width, self.screen_height))
        pygame.display.set_caption("Brick Breaker")
        clock = pygame.time.Clock()
        
        self._running = True
        while self._running:
            self._handle_events()
            self._update()
            self._draw(screen)
            clock.tick(60)
            
        pygame.quit()

    def _handle_events(self) -> None:
        """Handle pygame events including quit and keyboard input."""
        for event in pygame.event.get():
            if event.type == pygame.QUIT:
                self._running = False

    def _update(self) -> None:
        """Update game state including positions and collisions."""
        # Move the ball
        self.ball.move()
        
        # Check wall collisions
        wall_collisions = check_wall_collision(
            self.ball.rect, 
            self.screen_width, 
            self.screen_height
        )
        
        # Handle wall bounces
        if wall_collisions['left'] or wall_collisions['right']:
            self.ball.bounce(horizontal=True)
        if wall_collisions['top']:
            self.ball.bounce(vertical=True)
        if wall_collisions['bottom']:
            # Reset ball position if it goes below the screen
            self.ball = Ball()
        
        # Check paddle collision
        if check_paddle_collision(self.ball.rect, self.paddle.rect):
            self.ball.bounce(vertical=True)
        
        # Check brick collisions
        for brick in self.bricks[:]:  # Iterate over a copy to allow removal
            if brick.is_active and check_collision(self.ball.rect, brick.rect):
                brick.destroy()
                self.ball.bounce(vertical=True)
                self.score.update(10)
                
                # Check win condition
                if self.score.is_win():
                    print("Congratulations! You've won!")
                    self._running = False

    def _draw(self, screen) -> None:
        """Draw all game elements to the screen."""
        screen.fill((0, 0, 0))  # Clear screen with black
        
        # Draw bricks
        for brick in self.bricks:
            if brick.is_active:
                pygame.draw.rect(screen, (255, 0, 0), brick.rect)
        
        # Draw paddle
        pygame.draw.rect(screen, (0, 255, 0), self.paddle.rect)
        
        # Draw ball
        pygame.draw.circle(screen, (0, 0, 255), (int(self.ball.x), int(self.ball.y)), self.ball.radius)
        
        # Draw score
        font = pygame.font.Font(None, 36)
        score_text = font.render(f"Score: {self.score.points}", True, (255, 255, 255))
        screen.blit(score_text, (10, 10))
        
        pygame.display.flip()