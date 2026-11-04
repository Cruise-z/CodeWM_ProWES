"""
Game lifecycle orchestration for the Brick Breaker game.

This module defines the main Game class that coordinates the game's
lifecycle, including initialization, main game loop, and cleanup.
"""

import pygame
from typing import List, Tuple
from .ball import Ball
from .paddle import Paddle
from .brick import Brick
from .collision import check_collision, handle_ball_brick_collision, check_paddle_collision, handle_ball_paddle_collision
from .score import Score


class Game:
    """Main game class that orchestrates the Brick Breaker game lifecycle."""

    def __init__(self, screen_width: int = 800, screen_height: int = 600) -> None:
        """
        Initialize the game with default settings.

        Args:
            screen_width: Width of the game screen (default: 800)
            screen_height: Height of the game screen (default: 600)
        """
        # Initialize Pygame
        pygame.init()
        
        # Screen setup
        self.screen_width = screen_width
        self.screen_height = screen_height
        self.screen = pygame.display.set_mode((screen_width, screen_height))
        pygame.display.set_caption("Brick Breaker")
        
        # Game objects
        self.ball = Ball(screen_width // 2, screen_height // 2)
        self.paddle = Paddle(screen_width // 2, screen_height - 50)
        
        # Create bricks
        self.bricks: List[Brick] = []
        self._create_bricks()
        
        # Score tracking
        self.score = Score()
        
        # Game state
        self.running = False
        self.clock = pygame.time.Clock()

    def _create_bricks(self) -> None:
        """Create a grid of bricks at the top of the screen."""
        brick_width = 75
        brick_height = 20
        brick_padding = 5
        brick_rows = 5
        brick_cols = 10
        
        # Calculate starting position to center the brick wall
        start_x = (self.screen_width - (brick_cols * (brick_width + brick_padding))) // 2
        start_y = 50
        
        # Create bricks in a grid pattern
        for row in range(brick_rows):
            for col in range(brick_cols):
                x = start_x + col * (brick_width + brick_padding)
                y = start_y + row * (brick_height + brick_padding)
                
                # Alternate colors for visual appeal
                colors = [(255, 0, 0), (255, 165, 0), (255, 255, 0), (0, 255, 0), (0, 0, 255)]
                color = colors[row % len(colors)]
                
                self.bricks.append(Brick(x, y, brick_width, brick_height, color))

    def run(self) -> None:
        """
        Run the main game loop.
        
        This method handles the game's main loop, processing events,
        updating game state, and rendering the screen.
        """
        self.running = True
        
        while self.running:
            # Handle events
            for event in pygame.event.get():
                if event.type == pygame.QUIT:
                    self.running = False
            
            # Handle continuous key presses for paddle movement
            keys = pygame.key.get_pressed()
            if keys[pygame.K_LEFT]:
                self.paddle.move('left', self.screen_width)
            if keys[pygame.K_RIGHT]:
                self.paddle.move('right', self.screen_width)
            
            # Update game state
            self._update()
            
            # Render everything
            self._render()
            
            # Control game speed
            self.clock.tick(60)
        
        # Clean up
        pygame.quit()

    def _update(self) -> None:
        """
        Update the game state for one frame.
        
        This includes moving the ball, checking collisions, and updating the score.
        """
        # Move the ball
        self.ball.move()
        
        # Check collisions with bricks
        for brick in self.bricks:
            if check_collision(self.ball, brick):
                handle_ball_brick_collision(self.ball, brick)
                break  # Only process one collision per frame for simplicity
        
        # Check collision with paddle
        if check_paddle_collision(self.ball, self.paddle):
            handle_ball_paddle_collision(self.ball, self.paddle)
        
        # Check if ball went out of bounds (loss condition)
        if self.ball.rect.y > self.screen_height:
            # Reset ball position for demo purposes
            self.ball.rect.x = self.screen_width // 2
            self.ball.rect.y = self.screen_height // 2
            self.ball.speed_x = 5.0
            self.ball.speed_y = -5.0
        
        # Update score based on destroyed bricks
        self.score.update(self.bricks)

    def _render(self) -> None:
        """
        Render the game state to the screen.
        
        This method clears the screen and draws all game objects.
        """
        # Fill the screen with black
        self.screen.fill((0, 0, 0))
        
        # Draw the ball
        pygame.draw.circle(
            self.screen,
            (255, 255, 255),
            (self.ball.rect.centerx, self.ball.rect.centery),
            self.ball.radius
        )
        
        # Draw the paddle
        pygame.draw.rect(
            self.screen,
            (255, 255, 255),
            self.paddle.rect
        )
        
        # Draw the bricks
        for brick in self.bricks:
            if not brick.destroyed:
                pygame.draw.rect(
                    self.screen,
                    brick.color,
                    brick.rect
                )
        
        # Draw the score
        font = pygame.font.Font(None, 36)
        score_text = font.render(f"Score: {self.score.value}", True, (255, 255, 255))
        self.screen.blit(score_text, (10, 10))
        
        # Update the display
        pygame.display.flip()