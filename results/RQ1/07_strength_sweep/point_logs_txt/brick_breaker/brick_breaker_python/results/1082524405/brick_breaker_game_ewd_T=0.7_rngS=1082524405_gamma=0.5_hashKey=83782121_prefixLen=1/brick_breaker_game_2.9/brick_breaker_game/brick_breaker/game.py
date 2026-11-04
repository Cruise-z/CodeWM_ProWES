"""
Game lifecycle orchestration for the Brick Breaker game.

This module coordinates the main game loop, initializing all game components
and managing the flow of gameplay.
"""

import pygame
from typing import List
from .ball import Ball
from .paddle import Paddle
from .brick import Brick
from .collision import check_collision, handle_ball_paddle_collision, handle_ball_brick_collision
from .score import Score


class Game:
    """Main game class that orchestrates the Brick Breaker gameplay."""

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
        
        # Create bricks - 10 rows, 8 columns
        self.bricks: List[Brick] = []
        brick_width = 75
        brick_height = 20
        brick_padding = 5
        brick_start_x = brick_padding
        brick_start_y = 50
        
        for row in range(10):
            for col in range(8):
                x = brick_start_x + col * (brick_width + brick_padding)
                y = brick_start_y + row * (brick_height + brick_padding)
                # Alternate colors for visual appeal
                color = (255, 0, 0) if row % 2 == 0 else (0, 255, 0)
                self.bricks.append(Brick(x, y, brick_width, brick_height, color))
        
        # Score tracking
        self.score = Score()
        
        # Game state
        self.running = False

    def run(self) -> None:
        """
        Run the main game loop.
        
        This method handles the game's execution cycle, including
        event processing, updating game state, and rendering graphics.
        """
        self.running = True
        clock = pygame.time.Clock()
        
        while self.running:
            # Handle events
            for event in pygame.event.get():
                if event.type == pygame.QUIT:
                    self.running = False
            
            # Get pressed keys for continuous input
            keys = pygame.key.get_pressed()
            
            # Move paddle based on key presses
            if keys[pygame.K_LEFT] or keys[pygame.K_a]:
                self.paddle.move('left', self.screen_width)
            if keys[pygame.K_RIGHT] or keys[pygame.K_d]:
                self.paddle.move('right', self.screen_width)
            
            # Update game objects
            self._update_game_state()
            
            # Render everything
            self._render()
            
            # Control game speed
            clock.tick(60)
        
        pygame.quit()

    def _update_game_state(self) -> None:
        """
        Update the state of all game objects.
        
        This includes moving the ball, checking collisions,
        updating scores, and handling win/loss conditions.
        """
        # Move the ball
        self.ball.move()
        
        # Check collision with walls (left/right)
        if self.ball.rect.left <= 0 or self.ball.rect.right >= self.screen_width:
            self.ball.bounce('horizontal')
        
        # Check collision with ceiling
        if self.ball.rect.top <= 0:
            self.ball.bounce('vertical')
        
        # Check collision with paddle
        if check_collision(self.ball, self.paddle):
            handle_ball_paddle_collision(self.ball, self.paddle)
        
        # Check collision with bricks
        for brick in self.bricks:
            if not brick.destroyed and check_collision(self.ball, brick):
                handle_ball_brick_collision(self.ball, brick)
                break  # Only process first collision
        
        # Update score
        self.score.update(self.bricks)
        
        # Check win condition
        if self.score.is_win(self.bricks):
            print("Congratulations! You won!")
            self.running = False
    
    def _render(self) -> None:
        """
        Render all game objects to the screen.
        
        This method clears the screen and draws all visible elements.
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
            (0, 255, 0),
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