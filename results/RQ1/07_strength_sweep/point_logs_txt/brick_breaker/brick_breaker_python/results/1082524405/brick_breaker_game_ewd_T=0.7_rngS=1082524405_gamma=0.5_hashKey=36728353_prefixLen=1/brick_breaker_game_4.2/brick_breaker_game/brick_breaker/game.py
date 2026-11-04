"""Game orchestration module for the brick breaker game."""

import pygame
from typing import List, Optional
from .ball import Ball
from .paddle import Paddle
from .brick import Brick
from .collision import check_collision, handle_ball_brick_collision, handle_ball_paddle_collision
from .score import Score


class Game:
    """Orchestrates the game lifecycle and manages game entities."""

    def __init__(self, screen_width: int = 800, screen_height: int = 600):
        """Initialize the game with screen dimensions and default entities.
        
        Args:
            screen_width: Width of the game screen (default: 800)
            screen_height: Height of the game screen (default: 600)
        """
        self.screen_width = screen_width
        self.screen_height = screen_height
        
        # Initialize game entities
        self.ball = Ball(screen_width // 2, screen_height // 2)
        self.paddle = Paddle(screen_width // 2, screen_height - 50)
        self.bricks: List[Brick] = []
        self.score = Score()
        
        # Create initial bricks (5 rows, 10 columns)
        self._create_bricks()
        
        # Game state
        self.lives = 3
        self.game_over = False
        self.winner = False
        
        # Initialize pygame
        pygame.init()
        self.screen = pygame.display.set_mode((screen_width, screen_height))
        pygame.display.set_caption("Brick Breaker")
        self.clock = pygame.time.Clock()

    def _create_bricks(self) -> None:
        """Create the initial set of bricks."""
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

    def _handle_collisions(self) -> None:
        """Handle all collisions between game entities."""
        # Ball and bricks collision
        for brick in self.bricks:
            if not brick.is_destroyed and check_collision(self.ball.rect, brick.rect):
                # Handle collision
                horizontal_bounce, vertical_bounce = handle_ball_brick_collision(self.ball.rect, brick.rect)
                self.ball.bounce(horizontal=horizontal_bounce, vertical=vertical_bounce)
                
                # Destroy brick
                brick.destroy()
                
                # Update score
                self.score.update(10)
                break  # Only process one collision per frame
        
        # Ball and paddle collision
        if check_collision(self.ball.rect, self.paddle.rect):
            horizontal_bounce, vertical_bounce = handle_ball_paddle_collision(self.ball.rect, self.paddle.rect)
            self.ball.bounce(horizontal=horizontal_bounce, vertical=vertical_bounce)
        
        # Ball and walls collision
        if self.ball.x - self.ball.radius <= 0 or self.ball.x + self.ball.radius >= self.screen_width:
            self.ball.bounce(horizontal=True)
        if self.ball.y - self.ball.radius <= 0:
            self.ball.bounce(vertical=True)
        
        # Ball and bottom boundary (lose life)
        if self.ball.y + self.ball.radius >= self.screen_height:
            self.lives -= 1
            if self.lives <= 0:
                self.game_over = True
            else:
                # Reset ball position
                self.ball = Ball(self.screen_width // 2, self.screen_height // 2)

    def _check_win_condition(self) -> None:
        """Check if the player has won the game."""
        destroyed_bricks = sum(1 for brick in self.bricks if brick.is_destroyed)
        if self.score.is_winner(destroyed_bricks, len(self.bricks)):
            self.winner = True
            self.game_over = True

    def run(self) -> None:
        """Run the main game loop."""
        running = True
        
        while running and not self.game_over:
            # Handle events
            for event in pygame.event.get():
                if event.type == pygame.QUIT:
                    running = False
            
            # Handle paddle movement
            keys = pygame.key.get_pressed()
            if keys[pygame.K_LEFT]:
                self.paddle.move_left()
            if keys[pygame.K_RIGHT]:
                self.paddle.move_right()
            
            # Keep paddle in bounds
            self.paddle.keep_in_bounds(self.screen_width)
            
            # Update ball position
            self.ball.move()
            
            # Handle collisions
            self._handle_collisions()
            
            # Check win condition
            self._check_win_condition()
            
            # Draw everything
            self.screen.fill((0, 0, 0))  # Clear screen with black
            
            # Draw ball
            pygame.draw.circle(
                self.screen, 
                (255, 255, 255), 
                (int(self.ball.x), int(self.ball.y)), 
                self.ball.radius
            )
            
            # Draw paddle
            pygame.draw.rect(
                self.screen, 
                (0, 255, 0), 
                self.paddle.rect
            )
            
            # Draw bricks
            for brick in self.bricks:
                if not brick.is_destroyed:
                    pygame.draw.rect(
                        self.screen, 
                        (255, 0, 0), 
                        brick.rect
                    )
            
            # Update display
            pygame.display.flip()
            self.clock.tick(60)  # 60 FPS
        
        # Game over screen
        if self.winner:
            font = pygame.font.Font(None, 74)
            text = font.render("You Win!", True, (255, 255, 255))
            text_rect = text.get_rect(center=(self.screen_width//2, self.screen_height//2))
            self.screen.blit(text, text_rect)
        else:
            font = pygame.font.Font(None, 74)
            text = font.render("Game Over", True, (255, 255, 255))
            text_rect = text.get_rect(center=(self.screen_width//2, self.screen_height//2))
            self.screen.blit(text, text_rect)
        
        pygame.display.flip()
        pygame.time.wait(3000)  # Show game over message for 3 seconds
        
        pygame.quit()