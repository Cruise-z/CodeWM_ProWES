"""Game orchestration module for the Brick Breaker game."""

import pygame
from typing import List, Optional
from .ball import Ball
from .paddle import Paddle
from .brick import Brick
from .collision import check_collision, handle_ball_paddle_collision, handle_ball_brick_collision
from .score import Score


class Game:
    """Orchestrates the overall game state and logic flow."""

    def __init__(self, screen_width: int = 800, screen_height: int = 600):
        """Initialize the game with default screen size.

        Args:
            screen_width: Width of the game screen.
            screen_height: Height of the game screen.
        """
        self.screen_width = screen_width
        self.screen_height = screen_height
        
        # Initialize game objects
        self.ball = Ball(
            x=screen_width // 2,
            y=screen_height // 2
        )
        self.paddle = Paddle(
            x=screen_width // 2 - 50,
            y=screen_height - 50
        )
        
        # Create bricks
        self.bricks: List[Brick] = []
        self._create_bricks()
        
        # Initialize score
        self.score = Score()
        
        # Game state
        self.running = False

    def _create_bricks(self) -> None:
        """Create a grid of bricks."""
        brick_width = 75
        brick_height = 20
        brick_padding = 5
        start_x = brick_padding
        start_y = 50
        columns = self.screen_width // (brick_width + brick_padding)
        rows = 5
        
        # Create bricks in a grid pattern
        for row in range(rows):
            for col in range(columns):
                x = start_x + col * (brick_width + brick_padding)
                y = start_y + row * (brick_height + brick_padding)
                # Alternate colors for visual appeal
                colors = [(255, 0, 0), (255, 165, 0), (255, 255, 0), (0, 255, 0), (0, 0, 255)]
                color = colors[row % len(colors)]
                self.bricks.append(Brick(x, y, brick_width, brick_height, color))

    def _handle_collisions(self) -> None:
        """Handle all collisions in the game."""
        # Ball and paddle collision
        if check_collision(self.ball.rect, self.paddle.rect):
            bounce_direction = handle_ball_paddle_collision(self.ball.rect, self.paddle.rect)
            self.ball.bounce(bounce_direction)
        
        # Ball and brick collisions
        bricks_to_destroy = []
        for brick in self.bricks:
            if not brick.destroyed and check_collision(self.ball.rect, brick.rect):
                bounce_direction = handle_ball_brick_collision(self.ball.rect, brick.rect)
                self.ball.bounce(bounce_direction)
                bricks_to_destroy.append(brick)
                self.score.update(points=10, bricks_destroyed=1)
        
        # Destroy bricks that were hit
        for brick in bricks_to_destroy:
            brick.destroy()

    def _check_game_conditions(self) -> None:
        """Check win/lose conditions."""
        # Check if level is complete
        if self.score.is_level_complete(len(self.bricks)):
            self.score.next_level()
            self._create_bricks()
            # Reset ball position
            self.ball.reset_position(self.screen_width // 2, self.screen_height // 2)
            
        # Check if game is over
        if self.score.is_game_over():
            self.running = False

    def _update_game_state(self) -> None:
        """Update the game state."""
        # Move the ball
        self.ball.move()
        
        # Handle collisions
        self._handle_collisions()
        
        # Check game conditions
        self._check_game_conditions()
        
        # Handle ball going out of bounds (lose life)
        if self.ball.rect.top > self.screen_height:
            self.score.lose_life()
            # Reset ball position
            self.ball.reset_position(self.screen_width // 2, self.screen_height // 2)
            # Check if game is over
            if self.score.is_game_over():
                self.running = False

    def run(self) -> None:
        """Main game loop."""
        pygame.init()
        screen = pygame.display.set_mode((self.screen_width, self.screen_height))
        pygame.display.set_caption("Brick Breaker")
        clock = pygame.time.Clock()
        
        self.running = True
        
        while self.running:
            # Handle events
            for event in pygame.event.get():
                if event.type == pygame.QUIT:
                    self.running = False
                    
            # Get pressed keys for continuous movement
            keys = pygame.key.get_pressed()
            if keys[pygame.K_LEFT]:
                self.paddle.move('left', self.screen_width)
            if keys[pygame.K_RIGHT]:
                self.paddle.move('right', self.screen_width)
                
            # Update game state
            self._update_game_state()
            
            # Draw everything
            screen.fill((0, 0, 0))  # Clear screen with black
            
            # Draw ball
            pygame.draw.circle(
                screen, 
                self.ball.color, 
                (self.ball.rect.centerx, self.ball.rect.centery), 
                self.ball.radius
            )
            
            # Draw paddle
            pygame.draw.rect(screen, self.paddle.color, self.paddle.rect)
            
            # Draw bricks
            for brick in self.bricks:
                if not brick.destroyed:
                    pygame.draw.rect(screen, brick.color, brick.rect)
            
            # Draw score
            font = pygame.font.SysFont(None, 36)
            score_text = font.render(f"Score: {self.score.get_score()}", True, (255, 255, 255))
            lives_text = font.render(f"Lives: {self.score.get_lives()}", True, (255, 255, 255))
            level_text = font.render(f"Level: {self.score.get_level()}", True, (255, 255, 255))
            
            screen.blit(score_text, (10, 10))
            screen.blit(lives_text, (10, 50))
            screen.blit(level_text, (10, 90))
            
            # Update display
            pygame.display.flip()
            clock.tick(60)
            
        pygame.quit()