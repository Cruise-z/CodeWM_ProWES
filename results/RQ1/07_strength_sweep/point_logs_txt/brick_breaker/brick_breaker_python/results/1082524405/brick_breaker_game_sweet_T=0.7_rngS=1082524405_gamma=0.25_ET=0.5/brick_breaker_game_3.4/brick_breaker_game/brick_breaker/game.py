"""
Game lifecycle orchestration for the Brick Breaker game.

This module manages the main game loop, coordinating the ball, paddle,
bricks, and score systems.
"""

import pygame
from typing import List, Tuple
from .ball import Ball
from .paddle import Paddle
from .brick import Brick
from .collision import check_collision, check_brick_collision, handle_collision
from .score import Score


class Game:
    """
    Main game class that orchestrates the game lifecycle.
    
    This class manages the game state, including the ball, paddle,
    bricks, and score, and controls the main game loop.
    """

    def __init__(self, screen_width: int = 800, screen_height: int = 600) -> None:
        """
        Initialize a new Game instance.
        
        Args:
            screen_width: Width of the game screen (default: 800)
            screen_height: Height of the game screen (default: 600)
        """
        # Game window dimensions
        self.screen_width: int = screen_width
        self.screen_height: int = screen_height
        
        # Initialize game entities
        self.ball: Ball = Ball(screen_width // 2, screen_height // 2)
        self.paddle: Paddle = Paddle(
            screen_width // 2 - 40, 
            screen_height - 30
        )
        
        # Create bricks (5 rows, 10 columns)
        self.bricks: List[Brick] = []
        brick_width = 60.0
        brick_height = 20.0
        brick_padding = 5.0
        start_x = (screen_width - (10 * (brick_width + brick_padding))) // 2
        start_y = 50
        
        for row in range(5):
            for col in range(10):
                x = start_x + col * (brick_width + brick_padding)
                y = start_y + row * (brick_height + brick_padding)
                self.bricks.append(Brick(x, y, brick_width, brick_height))
        
        # Initialize score
        self.score: Score = Score()
        
        # Game state
        self.lives: int = 3
        self.running: bool = True
        self.game_over: bool = False
        self.won: bool = False
        
        # Set initial ball velocity
        self.ball.vx = 3.0
        self.ball.vy = -3.0

    def run(self) -> None:
        """
        Run the main game loop.
        
        This method handles the game's main loop, processing events,
        updating game state, and rendering the game.
        """
        # Initialize pygame
        pygame.init()
        
        # Set up the display
        screen = pygame.display.set_mode((self.screen_width, self.screen_height))
        pygame.display.set_caption("Brick Breaker")
        clock = pygame.time.Clock()
        
        # Main game loop
        while self.running and not self.game_over:
            # Handle events
            for event in pygame.event.get():
                if event.type == pygame.QUIT:
                    self.running = False
                elif event.type == pygame.KEYDOWN:
                    if event.key == pygame.K_ESCAPE:
                        self.running = False
            
            # Handle paddle movement
            keys = pygame.key.get_pressed()
            if keys[pygame.K_LEFT]:
                self.paddle.move(-1)
            if keys[pygame.K_RIGHT]:
                self.paddle.move(1)
            
            # Keep paddle within screen bounds
            if self.paddle.x < 0:
                self.paddle.x = 0
            if self.paddle.x + self.paddle.width > self.screen_width:
                self.paddle.x = self.screen_width - self.paddle.width
            
            # Update ball position
            self.ball.move()
            
            # Handle collisions
            # Check collision with walls
            if self.ball.x - self.ball.radius <= 0 or self.ball.x + self.ball.radius >= self.screen_width:
                self.ball.bounce(horizontal=True)
            if self.ball.y - self.ball.radius <= 0:
                self.ball.bounce(vertical=True)
            
            # Check collision with paddle
            if check_collision(self.ball, self.paddle):
                handle_collision(self.ball, self.paddle)
            
            # Check collision with bricks
            bricks_to_remove = []
            for brick in self.bricks:
                if brick.alive and check_brick_collision(self.ball, brick):
                    handle_collision(self.ball, self.paddle, brick)
                    brick.destroy()
                    bricks_to_remove.append(brick)
                    self.score.update(10)
            
            # Remove destroyed bricks
            for brick in bricks_to_remove:
                self.bricks.remove(brick)
            
            # Check if ball is out of bounds (lose life)
            if self.ball.y > self.screen_height:
                self.lives -= 1
                if self.lives <= 0:
                    self.game_over = True
                else:
                    # Reset ball position
                    self.ball.x = self.screen_width // 2
                    self.ball.y = self.screen_height // 2
                    self.ball.vx = 3.0
                    self.ball.vy = -3.0
            
            # Check win condition
            if len([b for b in self.bricks if b.alive]) == 0:
                self.game_over = True
                self.won = True
            
            # Draw everything
            screen.fill((0, 0, 0))  # Clear screen with black
            
            # Draw ball
            pygame.draw.circle(
                screen, 
                (255, 255, 255), 
                (int(self.ball.x), int(self.ball.y)), 
                int(self.ball.radius)
            )
            
            # Draw paddle
            pygame.draw.rect(
                screen, 
                (255, 255, 255), 
                (self.paddle.x, self.paddle.y, self.paddle.width, self.paddle.height)
            )
            
            # Draw bricks
            for brick in self.bricks:
                if brick.alive:
                    pygame.draw.rect(
                        screen, 
                        (255, 0, 0), 
                        (brick.x, brick.y, brick.width, brick.height)
                    )
            
            # Draw score
            font = pygame.font.Font(None, 36)
            score_text = font.render(f"Score: {self.score.value}", True, (255, 255, 255))
            screen.blit(score_text, (10, 10))
            
            # Draw lives
            lives_text = font.render(f"Lives: {self.lives}", True, (255, 255, 255))
            screen.blit(lives_text, (10, 50))
            
            # Update display
            pygame.display.flip()
            clock.tick(60)  # Cap at 60 FPS
        
        # Game over screen
        if self.game_over:
            screen.fill((0, 0, 0))
            font = pygame.font.Font(None, 72)
            if self.won:
                text = font.render("You Win!", True, (0, 255, 0))
            else:
                text = font.render("Game Over", True, (255, 0, 0))
            screen.blit(text, (self.screen_width//2 - text.get_width()//2, self.screen_height//2 - text.get_height()//2))
            
            # Show final score
            score_font = pygame.font.Font(None, 36)
            score_text = score_font.render(f"Final Score: {self.score.value}", True, (255, 255, 255))
            screen.blit(score_text, (self.screen_width//2 - score_text.get_width()//2, self.screen_height//2 + 50))
            
            pygame.display.flip()
            
            # Wait a bit before quitting
            pygame.time.wait(3000)
        
        # Clean up
        pygame.quit()