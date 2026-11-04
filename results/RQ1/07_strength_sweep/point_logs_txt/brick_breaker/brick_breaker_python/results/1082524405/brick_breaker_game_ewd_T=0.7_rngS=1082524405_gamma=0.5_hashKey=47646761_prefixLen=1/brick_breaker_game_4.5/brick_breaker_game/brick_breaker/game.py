"""
Game module for the Brick Breaker game.

This module orchestrates the game lifecycle, managing the main game loop,
event handling, and coordination between game components.
"""

import pygame
from typing import List, Tuple
from .ball import Ball
from .paddle import Paddle
from .brick import Brick
from .collision import detect_collision, handle_ball_paddle_collision, handle_ball_brick_collision
from .score import Score


class Game:
    """
    Main game class that manages the game lifecycle and components.
    
    This class handles the game loop, event processing, and coordination
    between game entities like ball, paddle, bricks, and score tracking.
    """

    def __init__(self, screen_width: int = 800, screen_height: int = 600) -> None:
        """
        Initialize the game with default settings.
        
        Args:
            screen_width: Width of the game window (default: 800)
            screen_height: Height of the game window (default: 600)
        """
        # Initialize pygame
        pygame.init()
        
        # Game window settings
        self.screen_width = screen_width
        self.screen_height = screen_height
        self.screen = pygame.display.set_mode((screen_width, screen_height))
        pygame.display.set_caption("Brick Breaker")
        
        # Game clock for consistent frame rate
        self.clock = pygame.time.Clock()
        
        # Game components
        self.ball = Ball(screen_width // 2, screen_height // 2)
        self.paddle = Paddle(screen_width // 2 - 50, screen_height - 50)
        self.bricks: List[Brick] = []
        self.score = Score()
        
        # Game state
        self.running = False
        self.lives = 3
        
        # Initialize bricks
        self._initialize_bricks()

    def _initialize_bricks(self) -> None:
        """Create and position the bricks for the game."""
        # Clear existing bricks
        self.bricks.clear()
        
        # Brick settings
        brick_width = 80
        brick_height = 20
        brick_padding = 5
        rows = 5
        cols = 10
        
        # Calculate starting position to center the bricks
        total_width = cols * (brick_width + brick_padding) - brick_padding
        start_x = (self.screen_width - total_width) // 2
        start_y = 50
        
        # Create bricks
        for row in range(rows):
            for col in range(cols):
                x = start_x + col * (brick_width + brick_padding)
                y = start_y + row * (brick_height + brick_padding)
                self.bricks.append(Brick(x, y, brick_width, brick_height))

    def run(self) -> None:
        """
        Run the main game loop.
        
        This method handles events, updates game state, and renders the game.
        """
        self.running = True
        self.ball.start_moving()
        
        while self.running:
            # Handle events
            for event in pygame.event.get():
                if event.type == pygame.QUIT:
                    self.running = False
                elif event.type == pygame.KEYDOWN:
                    if event.key == pygame.K_ESCAPE:
                        self.running = False
            
            # Update game state
            self._update()
            
            # Render everything
            self._render()
            
            # Cap the frame rate
            self.clock.tick(60)

    def _update(self) -> None:
        """Update game state including positions and collisions."""
        # Move the paddle
        keys = pygame.key.get_pressed()
        direction = 0
        if keys[pygame.K_LEFT]:
            direction = -1
        elif keys[pygame.K_RIGHT]:
            direction = 1
        self.paddle.move(direction)
        
        # Constrain paddle to screen bounds
        self.paddle.constrain_to_bounds(0, self.screen_width)
        
        # Move the ball
        self.ball.move()
        
        # Ball collision with walls
        self._handle_wall_collisions()
        
        # Ball collision with paddle
        if detect_collision(self.ball, self.paddle):
            handle_ball_paddle_collision(self.ball, self.paddle)
        
        # Ball collision with bricks
        for brick in self.bricks:
            if not brick.destroyed and detect_collision(self.ball, brick):
                handle_ball_brick_collision(self.ball, brick)
                self.score.update(10)
                break  # Only handle first collision per frame
        
        # Check if ball is out of bounds (player loses a life)
        if self.ball.y > self.screen_height:
            self._lose_life()
        
        # Check win condition
        bricks_destroyed = sum(1 for brick in self.bricks if brick.destroyed)
        if self.score.is_win(bricks_destroyed, len(self.bricks)):
            print("Congratulations! You Win!")
            self.running = False
        
        # Check lose condition
        if self.score.is_lose(len(self.bricks) - bricks_destroyed, self.lives):
            print("Game Over! You Lose!")
            self.running = False

    def _handle_wall_collisions(self) -> None:
        """Handle collisions with the screen edges."""
        # Wall collision - left/right
        if self.ball.x - self.ball.radius <= 0 or self.ball.x + self.ball.radius >= self.screen_width:
            self.ball.bounce(horizontal=True)
        
        # Wall collision - top
        if self.ball.y - self.ball.radius <= 0:
            self.ball.bounce(vertical=True)
    
    def _lose_life(self) -> None:
        """Handle losing a life when the ball goes out of bounds."""
        self.lives -= 1
        # Reset ball position
        self.ball.reset_position(self.screen_width // 2, self.screen_height // 2)
        self.ball.start_moving()
        
        # If no lives left, game over
        if self.lives <= 0:
            self.running = False

    def _render(self) -> None:
        """Render all game elements to the screen."""
        # Fill screen with black
        self.screen.fill((0, 0, 0))
        
        # Draw paddle
        paddle_rect = self.paddle.get_rect()
        pygame.draw.rect(self.screen, (255, 255, 255), paddle_rect)
        
        # Draw ball
        ball_x, ball_y = self.ball.get_position()
        pygame.draw.circle(self.screen, (255, 255, 255), (int(ball_x), int(ball_y)), int(self.ball.radius))
        
        # Draw bricks
        for brick in self.bricks:
            if not brick.destroyed:
                brick_rect = brick.get_rect()
                pygame.draw.rect(self.screen, (255, 0, 0), brick_rect)
        
        # Draw score
        font = pygame.font.Font(None, 36)
        score_text = font.render(f"Score: {self.score.value}", True, (255, 255, 255))
        self.screen.blit(score_text, (10, 10))
        
        # Draw lives
        lives_text = font.render(f"Lives: {self.lives}", True, (255, 255, 255))
        self.screen.blit(lives_text, (10, 50))
        
        # Update display
        pygame.display.flip()