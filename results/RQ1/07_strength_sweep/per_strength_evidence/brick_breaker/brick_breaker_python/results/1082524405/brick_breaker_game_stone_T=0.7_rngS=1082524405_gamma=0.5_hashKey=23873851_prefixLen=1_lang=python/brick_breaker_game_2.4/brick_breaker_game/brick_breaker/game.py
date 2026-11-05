"""Game orchestration module for the Brick Breaker game."""

import pygame
from typing import List, Tuple
from .ball import Ball
from .paddle import Paddle
from .brick import Brick
from .collision import check_collision, handle_ball_paddle_collision, handle_ball_brick_collision
from .score import Score


class Game:
    """Orchestrates the overall game state and logic flow."""

    def __init__(self, screen_width: int = 800, screen_height: int = 600,
                 brick_rows: int = 5, brick_cols: int = 10) -> None:
        """Initialize the game with default settings.
        
        Args:
            screen_width: Width of the game screen (default: 800)
            screen_height: Height of the game screen (default: 600)
            brick_rows: Number of rows of bricks (default: 5)
            brick_cols: Number of columns of bricks (default: 10)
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
        brick_width = 75
        brick_height = 20
        brick_padding = 5
        start_x = (screen_width - (brick_cols * (brick_width + brick_padding))) // 2
        start_y = 50
        
        for row in range(brick_rows):
            for col in range(brick_cols):
                x = start_x + col * (brick_width + brick_padding)
                y = start_y + row * (brick_height + brick_padding)
                # Alternate colors for visual appeal
                colors = [(255, 0, 0), (255, 165, 0), (255, 255, 0), 
                         (0, 255, 0), (0, 0, 255)]
                color = colors[row % len(colors)]
                self.bricks.append(Brick(x, y, brick_width, brick_height, color))
        
        # Game state
        self.score = Score()
        self.lives = 3
        self.running = False
        
        # Clock for controlling frame rate
        self.clock = pygame.time.Clock()

    def run(self) -> None:
        """Main game loop."""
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
            self.update()
            
            # Render everything
            self.render()
            
            # Control frame rate
            self.clock.tick(60)
            
        pygame.quit()

    def update(self) -> None:
        """Update game objects and handle collisions."""
        # Move the ball
        self.ball.move()
        
        # Ball collision with walls
        if self.ball.x - self.ball.radius <= 0 or self.ball.x + self.ball.radius >= self.screen_width:
            self.ball.bounce('horizontal')
        if self.ball.y - self.ball.radius <= 0:
            self.ball.bounce('vertical')
            
        # Ball collision with paddle
        ball_rect = self.ball.rect
        paddle_rect = self.paddle.get_rect()
        paddle_collision = handle_ball_paddle_collision(ball_rect, paddle_rect)
        if paddle_collision != 'none':
            self.ball.bounce(paddle_collision)
            
        # Ball collision with bricks
        bricks_to_destroy = []
        for brick in self.bricks:
            if not brick.is_destroyed():
                brick_rect = brick.get_rect()
                brick_collision = handle_ball_brick_collision(ball_rect, brick_rect)
                if brick_collision != 'none':
                    self.ball.bounce(brick_collision)
                    bricks_to_destroy.append(brick)
                    break  # Only process one collision per frame
                    
        # Destroy bricks
        for brick in bricks_to_destroy:
            brick.destroy()
            self.score.update(1)
            
        # Check if ball is out of bounds (lose a life)
        if self.ball.y - self.ball.radius > self.screen_height:
            self.lives -= 1
            # Reset ball position
            self.ball = Ball(self.screen_width // 2, self.screen_height // 2)
            
        # Check win condition
        if self.score.is_game_won(len(self.bricks)):
            print("Congratulations! You won!")
            self.running = False
            
        # Check lose condition
        if self.score.is_game_lost(self.lives):
            print("Game Over! You lost.")
            self.running = False

    def render(self) -> None:
        """Draw all game objects on the screen."""
        # Fill screen with black
        self.screen.fill((0, 0, 0))
        
        # Draw paddle
        paddle_rect = self.paddle.get_rect()
        pygame.draw.rect(self.screen, (255, 255, 255), paddle_rect)
        
        # Draw ball
        pygame.draw.circle(self.screen, (255, 255, 255), 
                          (int(self.ball.x), int(self.ball.y)), 
                          self.ball.radius)
        
        # Draw bricks
        for brick in self.bricks:
            if not brick.is_destroyed():
                pygame.draw.rect(self.screen, brick.color, brick.get_rect())
        
        # Draw score and lives
        font = pygame.font.Font(None, 36)
        score_text = font.render(f"Score: {self.score.get_score()}", True, (255, 255, 255))
        lives_text = font.render(f"Lives: {self.lives}", True, (255, 255, 255))
        self.screen.blit(score_text, (10, 10))
        self.screen.blit(lives_text, (self.screen_width - 120, 10))
        
        # Update display
        pygame.display.flip()