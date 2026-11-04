"""Game orchestration module for the brick breaker game."""

import pygame
from typing import List, Optional
from brick_breaker.ball import Ball
from brick_breaker.paddle import Paddle
from brick_breaker.brick import Brick
from brick_breaker.collision import detect_collision, handle_ball_paddle_collision, handle_ball_brick_collision
from brick_breaker.score import Score


class Game:
    """Orchestrates the game lifecycle and manages game entities."""
    
    def __init__(self, screen_width: int = 800, screen_height: int = 600):
        """Initialize the game with default screen dimensions.
        
        Args:
            screen_width: Width of the game screen (default: 800)
            screen_height: Height of the game screen (default: 600)
        """
        self.screen_width = screen_width
        self.screen_height = screen_height
        
        # Initialize game entities
        self.ball = Ball(screen_width // 2, screen_height // 2)
        self.paddle = Paddle(screen_width // 2, screen_height - 50)
        
        # Create bricks (5 rows, 10 columns)
        self.bricks: List[Brick] = []
        brick_width = 75
        brick_height = 20
        brick_padding = 5
        start_x = brick_padding
        start_y = 50
        
        for row in range(5):
            for col in range(10):
                x = start_x + col * (brick_width + brick_padding)
                y = start_y + row * (brick_height + brick_padding)
                self.bricks.append(Brick(x, y, brick_width, brick_height))
        
        # Initialize score tracking
        self.score = Score()
        self.score.set_max_bricks(len(self.bricks))
        
        # Game state
        self.running = False
        
    def run(self) -> None:
        """Run the main game loop."""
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
                self.paddle.move(-1)
            if keys[pygame.K_RIGHT]:
                self.paddle.move(1)
                
            # Keep paddle within screen bounds
            paddle_bounds = self.paddle.get_bounds()
            if paddle_bounds[0] < 0:
                self.paddle.set_x(self.paddle.get_width() / 2)
            elif paddle_bounds[2] > self.screen_width:
                self.paddle.set_x(self.screen_width - self.paddle.get_width() / 2)
            
            # Update ball position
            self.ball.move()
            
            # Handle collisions
            # Ball with walls
            ball_bounds = self.ball.get_bounds()
            if ball_bounds[0] <= 0 or ball_bounds[2] >= self.screen_width:
                self.ball.bounce(horizontal=True)
            if ball_bounds[1] <= 0:
                self.ball.bounce(vertical=True)
                
            # Ball with paddle
            if detect_collision(self.ball, self.paddle):
                handle_ball_paddle_collision(self.ball, self.paddle)
                
            # Ball with bricks
            for brick in self.bricks:
                if not brick.is_destroyed() and detect_collision(self.ball, brick):
                    handle_ball_brick_collision(self.ball, brick)
                    self.score.increment_destroyed_bricks()
                    self.score.update()
                    break
                    
            # Check win condition
            if self.score.is_win():
                print("Congratulations! You won!")
                self.running = False
                
            # Check loss condition
            if self.score.is_loss(self.ball.get_position()[1], self.screen_height):
                print("Game Over! You lost!")
                self.running = False
            
            # Drawing
            screen.fill((0, 0, 0))  # Clear screen with black
            
            # Draw ball
            pygame.draw.circle(
                screen, 
                (255, 255, 255), 
                (int(self.ball.get_position()[0]), int(self.ball.get_position()[1])), 
                self.ball.radius
            )
            
            # Draw paddle
            paddle_bounds = self.paddle.get_bounds()
            pygame.draw.rect(
                screen,
                (0, 255, 0),
                (
                    int(paddle_bounds[0]),
                    int(paddle_bounds[1]),
                    int(paddle_bounds[2] - paddle_bounds[0]),
                    int(paddle_bounds[3] - paddle_bounds[1])
                )
            )
            
            # Draw bricks
            for brick in self.bricks:
                if not brick.is_destroyed():
                    brick_bounds = brick.get_bounds()
                    pygame.draw.rect(
                        screen,
                        (255, 0, 0),
                        (
                            int(brick_bounds[0]),
                            int(brick_bounds[1]),
                            int(brick_bounds[2] - brick_bounds[0]),
                            int(brick_bounds[3] - brick_bounds[1])
                        )
                    )
            
            # Display score
            font = pygame.font.Font(None, 36)
            score_text = font.render(f"Score: {self.score.get_score()}", True, (255, 255, 255))
            screen.blit(score_text, (10, 10))
            
            pygame.display.flip()
            clock.tick(60)  # 60 FPS
            
        pygame.quit()