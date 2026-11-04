"""
Game lifecycle orchestration for the Brick Breaker game.

This module manages the main game loop, initializes game components,
and coordinates the interaction between different game entities.
"""

import pygame
from typing import List, Tuple
from .ball import Ball
from .paddle import Paddle
from .brick import Brick
from .collision import check_collision, handle_ball_paddle_collision, handle_ball_brick_collision
from .score import Score


class Game:
    """Orchestrates the overall game lifecycle and manages game entities."""

    def __init__(self, screen_width: int = 800, screen_height: int = 600) -> None:
        """
        Initialize the game with screen dimensions and default game entities.

        Args:
            screen_width: Width of the game screen (default: 800)
            screen_height: Height of the game screen (default: 600)
        """
        # Screen setup
        self.screen_width = screen_width
        self.screen_height = screen_height
        
        # Game entities
        self.ball = Ball(screen_width // 2, screen_height // 2)
        self.paddle = Paddle(screen_width // 2, screen_height - 50)
        self.bricks: List[Brick] = []
        self.score = Score()
        
        # Game state
        self.running = False
        self.balls_lost = 0
        self.max_balls = 3
        self.bricks_destroyed = 0
        self.total_bricks = 0
        
        # Initialize bricks
        self._initialize_bricks()

    def _initialize_bricks(self) -> None:
        """Create and position the bricks at the top of the screen."""
        brick_rows = 5
        brick_cols = 10
        brick_width = 75
        brick_height = 20
        brick_padding = 5
        brick_offset_x = (self.screen_width - (brick_cols * (brick_width + brick_padding))) // 2
        brick_offset_y = 50
        
        self.bricks.clear()
        for row in range(brick_rows):
            for col in range(brick_cols):
                x = brick_offset_x + col * (brick_width + brick_padding)
                y = brick_offset_y + row * (brick_height + brick_padding)
                brick = Brick(x, y)
                self.bricks.append(brick)
                
        self.total_bricks = len(self.bricks)
        self.bricks_destroyed = 0

    def run(self) -> None:
        """
        Run the main game loop.
        
        Initializes pygame, sets up the display, and runs the game until
        the player wins, loses, or exits.
        """
        pygame.init()
        screen = pygame.display.set_mode((self.screen_width, self.screen_height))
        clock = pygame.time.Clock()
        pygame.display.set_caption("Brick Breaker")
        
        self.running = True
        
        while self.running:
            # Handle events
            for event in pygame.event.get():
                if event.type == pygame.QUIT:
                    self.running = False
                    
            # Handle paddle movement
            keys = pygame.key.get_pressed()
            if keys[pygame.K_LEFT]:
                self.paddle.move('left', self.screen_width)
            if keys[pygame.K_RIGHT]:
                self.paddle.move('right', self.screen_width)
                
            # Update game state
            self._update_game_state()
            
            # Draw everything
            screen.fill((0, 0, 0))  # Clear screen with black
            self._draw_game_elements(screen)
            
            # Update display
            pygame.display.flip()
            clock.tick(60)  # 60 FPS
            
        pygame.quit()

    def _update_game_state(self) -> None:
        """Update the positions of game entities and check for collisions."""
        # Move the ball
        self.ball.move()
        
        # Check collisions
        self._check_ball_paddle_collision()
        self._check_ball_brick_collisions()
        
        # Check if ball is out of bounds
        if self.ball.rect.top > self.screen_height:
            self._handle_ball_lost()
            
        # Check win/lose conditions
        if self.score.is_win(self.bricks_destroyed, self.total_bricks):
            print("Congratulations! You won!")
            self.running = False
        elif self.score.is_loss(self.balls_lost, self.max_balls):
            print("Game Over! You lost.")
            self.running = False

    def _check_ball_paddle_collision(self) -> None:
        """Check and handle collision between ball and paddle."""
        if check_collision(self.ball, self.paddle):
            handle_ball_paddle_collision(self.ball, self.paddle)

    def _check_ball_brick_collisions(self) -> None:
        """Check and handle collisions between ball and bricks."""
        for brick in self.bricks:
            if brick.visible and check_collision(self.ball, brick):
                handle_ball_brick_collision(self.ball, brick)
                self.score.update(10)
                self.bricks_destroyed += 1
                break  # Only handle one collision per frame

    def _handle_ball_lost(self) -> None:
        """Handle what happens when a ball is lost."""
        self.balls_lost += 1
        # Reset ball position
        self.ball.reset_position(self.screen_width // 2, self.screen_height // 2)

    def _draw_game_elements(self, screen: pygame.Surface) -> None:
        """Draw all visible game elements on the screen."""
        # Draw paddle
        pygame.draw.rect(screen, (255, 255, 255), self.paddle.rect)
        
        # Draw ball
        pygame.draw.circle(screen, (255, 255, 255), 
                          (int(self.ball.rect.centerx), int(self.ball.rect.centery)), 
                          self.ball.radius)
        
        # Draw bricks
        for brick in self.bricks:
            if brick.visible:
                pygame.draw.rect(screen, brick.color, brick.rect)
                
        # Draw score
        font = pygame.font.SysFont(None, 36)
        score_text = font.render(f"Score: {self.score.value}", True, (255, 255, 255))
        screen.blit(score_text, (10, 10))
        
        # Draw balls remaining
        balls_text = font.render(f"Balls: {self.max_balls - self.balls_lost}", True, (255, 255, 255))
        screen.blit(balls_text, (10, 50))