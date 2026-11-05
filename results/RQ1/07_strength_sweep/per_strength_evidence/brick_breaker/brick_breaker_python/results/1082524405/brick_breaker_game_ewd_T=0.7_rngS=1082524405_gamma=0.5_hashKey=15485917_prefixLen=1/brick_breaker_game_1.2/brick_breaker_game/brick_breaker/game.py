"""
Game lifecycle orchestration for the brick breaker game.

This module manages the main game loop, initializes game components,
and coordinates the interaction between game entities.
"""

import pygame
from typing import List, Optional
from .ball import Ball
from .paddle import Paddle
from .brick import Brick
from .collision import check_collision, check_brick_collision, check_wall_collision
from .score import Score


class Game:
    """
    Main game class that orchestrates the brick breaker gameplay.
    
    This class manages the game loop, initializes all game components,
    and handles the interaction between entities.
    """

    def __init__(self, screen_width: int = 800, screen_height: int = 600):
        """
        Initialize the game with default screen dimensions.
        
        Args:
            screen_width: Width of the game screen (default: 800)
            screen_height: Height of the game screen (default: 600)
        """
        self.screen_width = screen_width
        self.screen_height = screen_height
        
        # Initialize game components
        self.ball = Ball(
            x=screen_width // 2,
            y=screen_height // 2
        )
        
        self.paddle = Paddle(
            x=screen_width // 2 - 50,
            y=screen_height - 50
        )
        
        self.bricks: List[Brick] = []
        self.score = Score()
        
        # Initialize bricks
        self._initialize_bricks()
        
        # Set total bricks for score tracking
        self.score.set_total_bricks(len(self.bricks))
        
        # Game state
        self.running = False

    def _initialize_bricks(self) -> None:
        """Initialize the brick layout."""
        brick_width = 75
        brick_height = 20
        brick_padding = 5
        rows = 5
        cols = 10
        
        # Calculate starting position to center the bricks
        start_x = (self.screen_width - (cols * (brick_width + brick_padding) - brick_padding)) // 2
        start_y = 50
        
        # Create bricks in a grid pattern
        for row in range(rows):
            for col in range(cols):
                x = start_x + col * (brick_width + brick_padding)
                y = start_y + row * (brick_height + brick_padding)
                
                # Alternate colors for visual appeal
                colors = [(255, 0, 0), (255, 165, 0), (255, 255, 0), (0, 255, 0), (0, 0, 255)]
                color = colors[row % len(colors)]
                
                self.bricks.append(Brick(x, y, brick_width, brick_height, color))

    def run(self) -> None:
        """
        Run the main game loop.
        
        This method initializes the Pygame environment, runs the game loop,
        and handles game state transitions.
        """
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
            
            # Handle paddle movement
            keys = pygame.key.get_pressed()
            if keys[pygame.K_LEFT]:
                self.paddle.move(-1)
            if keys[pygame.K_RIGHT]:
                self.paddle.move(1)
            
            # Keep paddle within screen bounds
            self.paddle.clamp_to_bounds(0, self.screen_width - self.paddle.width)
            
            # Move the ball
            self.ball.move()
            
            # Check wall collisions
            wall_collisions = check_wall_collision(self.ball, self.screen_width, self.screen_height)
            
            # Handle wall collisions
            if wall_collisions['left'] or wall_collisions['right']:
                self.ball.bounce(horizontal=True)
            if wall_collisions['top']:
                self.ball.bounce(vertical=True)
            if wall_collisions['bottom']:
                # Player loses a life
                self.score.lose_life()
                # Reset ball position
                self.ball.reset_position(self.screen_width // 2, self.screen_height // 2)
            
            # Check paddle collision
            if check_collision(self.ball, self.paddle):
                # Calculate bounce angle based on where the ball hits the paddle
                paddle_center = self.paddle.get_center_x()
                ball_center = self.ball.x
                
                # Determine bounce direction
                if ball_center < paddle_center:
                    # Hit left side of paddle
                    self.ball.bounce(horizontal=True, vertical=True)
                elif ball_center > paddle_center:
                    # Hit right side of paddle
                    self.ball.bounce(horizontal=True, vertical=True)
                else:
                    # Hit center of paddle
                    self.ball.bounce(vertical=True)
            
            # Check brick collisions
            for brick in self.bricks:
                if not brick.is_destroyed() and check_brick_collision(self.ball, brick):
                    brick.destroy()
                    self.score.increment_bricks_destroyed()
                    self.score.update()
                    self.ball.bounce(vertical=True)
                    break  # Only handle one collision per frame
            
            # Check win condition
            if self.score.is_win():
                print("Congratulations! You won!")
                self.running = False
            
            # Check game over condition
            if self.score.is_game_over():
                print("Game Over! You lost all your lives.")
                self.running = False
            
            # Draw everything
            screen.fill((0, 0, 0))  # Clear screen with black
            
            # Draw ball
            pygame.draw.circle(screen, (255, 255, 255), (int(self.ball.x), int(self.ball.y)), self.ball.radius)
            
            # Draw paddle
            pygame.draw.rect(screen, (255, 255, 255), self.paddle.rect)
            
            # Draw bricks
            for brick in self.bricks:
                if not brick.is_destroyed():
                    pygame.draw.rect(screen, brick.color, brick.rect)
            
            # Draw score
            font = pygame.font.Font(None, 36)
            score_text = font.render(f"Score: {self.score.get_score()}", True, (255, 255, 255))
            screen.blit(score_text, (10, 10))
            
            # Draw lives
            lives_text = font.render(f"Lives: {self.score.get_lives()}", True, (255, 255, 255))
            screen.blit(lives_text, (10, 50))
            
            pygame.display.flip()
            clock.tick(60)  # 60 FPS
        
        pygame.quit()