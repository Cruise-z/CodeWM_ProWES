"""
Game lifecycle orchestration for the Brick Breaker game.

This module manages the main game loop, initializes game entities,
and coordinates the interaction between different game components.
"""

import pygame
from typing import List, Optional
from .ball import Ball
from .paddle import Paddle
from .brick import Brick
from .collision import check_collision
from .score import Score


class Game:
    """
    Main game class that orchestrates the Brick Breaker gameplay.
    
    This class handles the game loop, entity management, collision detection,
    and score tracking.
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
        
        # Game window setup
        self.screen_width = screen_width
        self.screen_height = screen_height
        self.screen = pygame.display.set_mode((screen_width, screen_height))
        pygame.display.set_caption("Brick Breaker")
        
        # Game entities
        self.ball: Optional[Ball] = None
        self.paddle: Optional[Paddle] = None
        self.bricks: List[Brick] = []
        self.score: Optional[Score] = None
        
        # Game state
        self.running = False
        self.clock = pygame.time.Clock()
        
        # Initialize game entities
        self._initialize_entities()

    def _initialize_entities(self) -> None:
        """Initialize all game entities with default positions and settings."""
        # Create ball
        ball_x = self.screen_width // 2
        ball_y = self.screen_height // 2
        self.ball = Ball(ball_x, ball_y)
        
        # Create paddle
        paddle_x = self.screen_width // 2
        paddle_y = self.screen_height - 50
        self.paddle = Paddle(paddle_x, paddle_y)
        
        # Create bricks
        self.bricks = []
        brick_rows = 5
        brick_cols = 10
        brick_width = 75
        brick_height = 20
        brick_padding = 5
        brick_offset_x = 50
        brick_offset_y = 50
        
        for row in range(brick_rows):
            for col in range(brick_cols):
                x = brick_offset_x + col * (brick_width + brick_padding)
                y = brick_offset_y + row * (brick_height + brick_padding)
                self.bricks.append(Brick(x, y, brick_width, brick_height))
        
        # Create score tracker
        self.score = Score()
        self.score.set_total_bricks(len(self.bricks))

    def _handle_events(self) -> None:
        """Process pygame events."""
        for event in pygame.event.get():
            if event.type == pygame.QUIT:
                self.running = False

    def _update_ball(self) -> None:
        """Update ball position and handle wall collisions."""
        if self.ball is None:
            return
            
        # Move the ball
        self.ball.move()
        
        # Wall collision detection (left/right)
        if self.ball.rect.left <= 0 or self.ball.rect.right >= self.screen_width:
            self.ball.bounce(horizontal=True)
            
        # Wall collision detection (top)
        if self.ball.rect.top <= 0:
            self.ball.bounce(vertical=True)
            
        # Bottom boundary - lose a life
        if self.ball.rect.bottom >= self.screen_height:
            if self.score is not None:
                self.score.lose_life()
            # Reset ball position
            if self.ball is not None:
                self.ball.reset_position(self.screen_width // 2, self.screen_height // 2)

    def _update_paddle(self) -> None:
        """Update paddle position based on keyboard input."""
        keys = pygame.key.get_pressed()
        direction = 0
        if keys[pygame.K_LEFT]:
            direction = -1
        elif keys[pygame.K_RIGHT]:
            direction = 1
            
        if self.paddle is not None:
            self.paddle.move(direction)
            
            # Keep paddle within screen bounds
            if self.paddle.rect.left < 0:
                self.paddle.rect.left = 0
                self.paddle.x = self.paddle.rect.centerx
            elif self.paddle.rect.right > self.screen_width:
                self.paddle.rect.right = self.screen_width
                self.paddle.x = self.paddle.rect.centerx

    def _check_collisions(self) -> None:
        """Check for collisions between entities and handle responses."""
        if self.ball is None or self.paddle is None or self.score is None:
            return
            
        # Ball-paddle collision
        if check_collision(self.ball, self.paddle):
            self.ball.bounce(vertical=True)
            
        # Ball-brick collisions
        bricks_to_destroy = []
        for brick in self.bricks:
            if not brick.is_destroyed() and check_collision(self.ball, brick):
                bricks_to_destroy.append(brick)
                self.ball.bounce(vertical=True)
                
        # Destroy collided bricks and update score
        for brick in bricks_to_destroy:
            brick.destroy()
            self.score.update(1)

    def _draw_entities(self) -> None:
        """Draw all game entities on the screen."""
        # Fill screen with black
        self.screen.fill((0, 0, 0))
        
        # Draw ball
        if self.ball is not None:
            pygame.draw.circle(
                self.screen,
                (255, 255, 255),
                (int(self.ball.x), int(self.ball.y)),
                self.ball.radius
            )
            
        # Draw paddle
        if self.paddle is not None:
            pygame.draw.rect(
                self.screen,
                (0, 255, 0),
                self.paddle.rect
            )
            
        # Draw bricks
        for brick in self.bricks:
            if not brick.is_destroyed():
                pygame.draw.rect(
                    self.screen,
                    (255, 0, 0),
                    brick.rect
                )
                
        # Draw score
        font = pygame.font.Font(None, 36)
        score_text = font.render(f"Score: {self.score.get_score()}", True, (255, 255, 255))
        lives_text = font.render(f"Lives: {self.score.get_lives()}", True, (255, 255, 255))
        self.screen.blit(score_text, (10, 10))
        self.screen.blit(lives_text, (10, 50))
        
        # Draw game over or win message
        if self.score.is_game_over():
            game_over_font = pygame.font.Font(None, 72)
            game_over_text = game_over_font.render("GAME OVER", True, (255, 0, 0))
            text_rect = game_over_text.get_rect(center=(self.screen_width//2, self.screen_height//2))
            self.screen.blit(game_over_text, text_rect)
        elif self.score.is_win():
            win_font = pygame.font.Font(None, 72)
            win_text = win_font.render("YOU WIN!", True, (0, 255, 0))
            text_rect = win_text.get_rect(center=(self.screen_width//2, self.screen_height//2))
            self.screen.blit(win_text, text_rect)
            
        # Update display
        pygame.display.flip()

    def _check_game_end_conditions(self) -> None:
        """Check if the game should end based on win/lose conditions."""
        if self.score is None:
            return
            
        if self.score.is_game_over() or self.score.is_win():
            self.running = False

    def run(self) -> None:
        """
        Run the main game loop.
        
        This method initializes the game state and runs until the game ends.
        """
        self.running = True
        
        while self.running:
            self._handle_events()
            self._update_ball()
            self._update_paddle()
            self._check_collisions()
            self._check_game_end_conditions()
            self._draw_entities()
            self.clock.tick(60)  # 60 FPS
            
        # Clean up pygame
        pygame.quit()