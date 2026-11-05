"""Game orchestration module for the Brick Breaker game."""

import pygame
from typing import List, Optional
from .ball import Ball
from .paddle import Paddle
from .brick import Brick
from .collision import check_collision
from .score import Score


class Game:
    """Orchestrates the main game loop and manages game entities."""
    
    def __init__(self, screen_width: int = 800, screen_height: int = 600):
        """Initialize the game with default screen size.
        
        Args:
            screen_width: Width of the game screen (default: 800)
            screen_height: Height of the game screen (default: 600)
        """
        self.screen_width = screen_width
        self.screen_height = screen_height
        self.ball = Ball(screen_width // 2, screen_height // 2)
        self.paddle = Paddle(screen_width // 2 - 40, screen_height - 30)
        self.bricks: List[Brick] = []
        self.score = Score()
        self.lives = 3
        self.game_over = False
        self.won = False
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
        
        for row in range(brick_rows):
            for col in range(brick_cols):
                x = brick_offset_x + col * (brick_width + brick_padding)
                y = brick_offset_y + row * (brick_height + brick_padding)
                self.bricks.append(Brick(x, y, 1))
    
    def run(self) -> None:
        """Run the main game loop."""
        pygame.init()
        screen = pygame.display.set_mode((self.screen_width, self.screen_height))
        clock = pygame.time.Clock()
        pygame.display.set_caption("Brick Breaker")
        
        while not self.game_over:
            # Handle events
            for event in pygame.event.get():
                if event.type == pygame.QUIT:
                    self.game_over = True
            
            # Handle paddle movement
            keys = pygame.key.get_pressed()
            if keys[pygame.K_LEFT]:
                self.paddle.move('left', self.screen_width)
            if keys[pygame.K_RIGHT]:
                self.paddle.move('right', self.screen_width)
            
            # Update game state
            self._update()
            
            # Draw everything
            screen.fill((0, 0, 0))  # Clear screen with black
            self._draw(screen)
            pygame.display.flip()
            clock.tick(60)  # 60 FPS
        
        pygame.quit()
    
    def _update(self) -> None:
        """Update the game state for one frame."""
        # Move the ball
        self.ball.move()
        
        # Check for collisions
        self._handle_collisions()
        
        # Check if ball is out of bounds
        if self.ball.y > self.screen_height:
            self.lives -= 1
            if self.lives <= 0:
                self.game_over = True
            else:
                # Reset ball position
                self.ball.x = self.screen_width // 2
                self.ball.y = self.screen_height // 2
                self.ball.dx = self.ball.speed
                self.ball.dy = -self.ball.speed
        
        # Check win condition
        if self.score.is_win(len([b for b in self.bricks if not b.destroyed]), len(self.bricks)):
            self.won = True
            self.game_over = True
    
    def _handle_collisions(self) -> None:
        """Handle all collision detection and responses."""
        # Ball vs Paddle collision
        if check_collision(self.ball, self.paddle):
            self.ball.bounce('vertical')
        
        # Ball vs Brick collisions
        bricks_to_remove = []
        for brick in self.bricks:
            if check_collision(self.ball, brick):
                if brick.destroy():
                    bricks_to_remove.append(brick)
                self.ball.bounce('vertical')
                self.score.update(10)
        
        # Remove destroyed bricks
        for brick in bricks_to_remove:
            self.bricks.remove(brick)
    
    def _draw(self, screen) -> None:
        """Draw all game elements on the screen."""
        # Draw ball
        pygame.draw.circle(screen, (255, 255, 255), (int(self.ball.x), int(self.ball.y)), int(self.ball.radius))
        
        # Draw paddle
        pygame.draw.rect(screen, (255, 255, 255), 
                        (int(self.paddle.x), int(self.paddle.y), 
                         int(self.paddle.width), int(self.paddle.height)))
        
        # Draw bricks
        for brick in self.bricks:
            pygame.draw.rect(screen, (255, 0, 0), 
                            (int(brick.x), int(brick.y), 
                             int(brick.width), int(brick.height)))
        
        # Draw score and lives
        font = pygame.font.Font(None, 36)
        score_text = font.render(f"Score: {self.score.value}", True, (255, 255, 255))
        lives_text = font.render(f"Lives: {self.lives}", True, (255, 255, 255))
        screen.blit(score_text, (10, 10))
        screen.blit(lives_text, (10, 50))
        
        # Draw win/lose message
        if self.won:
            win_text = font.render("You Win!", True, (0, 255, 0))
            screen.blit(win_text, (self.screen_width//2 - 50, self.screen_height//2))
        elif self.game_over and not self.won:
            lose_text = font.render("Game Over", True, (255, 0, 0))
            screen.blit(lose_text, (self.screen_width//2 - 70, self.screen_height//2))