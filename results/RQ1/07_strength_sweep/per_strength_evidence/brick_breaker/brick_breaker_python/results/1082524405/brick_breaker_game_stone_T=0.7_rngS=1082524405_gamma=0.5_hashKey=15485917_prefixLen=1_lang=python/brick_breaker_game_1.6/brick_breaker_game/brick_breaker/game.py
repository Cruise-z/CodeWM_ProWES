"""
Game lifecycle orchestration for the brick breaker game.

This module defines the main Game class which coordinates the game loop,
manages game entities, and implements the core game logic.
"""

import pygame
from typing import List, Tuple
from .ball import Ball
from .paddle import Paddle
from .brick import Brick
from .collision import check_collision, handle_collision
from .score import Score


class Game:
    """
    Main game class that orchestrates the brick breaker game lifecycle.
    
    This class manages the game entities (ball, paddle, bricks), handles
    game logic (movement, collisions, scoring), and controls the main game loop.
    """

    def __init__(self, width: int = 800, height: int = 600):
        """
        Initialize a new Game instance.
        
        Args:
            width: Width of the game window (default: 800)
            height: Height of the game window (default: 600)
        """
        self.width: int = width
        self.height: int = height
        
        # Initialize game entities
        self.ball: Ball = Ball(width // 2, height // 2)
        self.paddle: Paddle = Paddle(width // 2 - 50, height - 50)
        
        # Create bricks - 10 rows of 8 bricks
        self.bricks: List[Brick] = []
        brick_width = 75
        brick_height = 20
        brick_padding = 5
        start_x = (width - (8 * (brick_width + brick_padding))) // 2
        start_y = 50
        
        for row in range(10):
            for col in range(8):
                x = start_x + col * (brick_width + brick_padding)
                y = start_y + row * (brick_height + brick_padding)
                self.bricks.append(Brick(x, y, brick_width, brick_height))
        
        self.score: Score = Score()
        self.running: bool = False

    def run(self) -> None:
        """
        Run the main game loop.
        
        This method initializes pygame, sets up the display, and runs the
        game loop until the game is exited.
        """
        pygame.init()
        screen = pygame.display.set_mode((self.width, self.height))
        pygame.display.set_caption("Brick Breaker")
        clock = pygame.time.Clock()
        
        self.running = True
        
        while self.running:
            # Handle events
            for event in pygame.event.get():
                if event.type == pygame.QUIT:
                    self.running = False
            
            # Handle keyboard input for paddle movement
            keys = pygame.key.get_pressed()
            if keys[pygame.K_LEFT]:
                self.paddle.move(-1)
            if keys[pygame.K_RIGHT]:
                self.paddle.move(1)
            
            # Keep paddle within screen bounds
            if self.paddle.x < 0:
                self.paddle.x = 0
            if self.paddle.x + self.paddle.width > self.width:
                self.paddle.x = self.width - self.paddle.width
            
            # Move the ball
            self.ball.move()
            
            # Check for collisions with walls
            if self.ball.x - self.ball.radius <= 0 or self.ball.x + self.ball.radius >= self.width:
                self.ball.bounce(horizontal=True)
            if self.ball.y - self.ball.radius <= 0:
                self.ball.bounce(vertical=True)
            
            # Check for collision with paddle
            if check_collision(self.ball, self.paddle):
                handle_collision(self.ball, self.paddle)
            
            # Check for collision with bricks
            bricks_to_remove = []
            for brick in self.bricks:
                if brick.is_active and check_collision(self.ball, brick):
                    handle_collision(self.ball, brick)
                    brick.destroy()
                    bricks_to_remove.append(brick)
                    self.score.update(10)
            
            # Remove destroyed bricks
            for brick in bricks_to_remove:
                self.bricks.remove(brick)
            
            # Check if ball went below the screen
            if self.ball.y > self.height:
                # Reset ball position
                self.ball.x = self.width // 2
                self.ball.y = self.height // 2
                self.ball.dx = 5.0
                self.ball.dy = -5.0
            
            # Check for win condition
            if all(not brick.is_active for brick in self.bricks):
                print(self.score.get_win_message(len([b for b in self.bricks if not b.is_active]), len(self.bricks)))
                self.running = False
            
            # Draw everything
            screen.fill((0, 0, 0))  # Clear screen with black
            
            # Draw ball
            pygame.draw.circle(screen, (255, 255, 255), (int(self.ball.x), int(self.ball.y)), int(self.ball.radius))
            
            # Draw paddle
            pygame.draw.rect(screen, (0, 255, 0), 
                           (int(self.paddle.x), int(self.paddle.y), 
                            int(self.paddle.width), int(self.paddle.height)))
            
            # Draw bricks
            for brick in self.bricks:
                if brick.is_active:
                    pygame.draw.rect(screen, (255, 0, 0), 
                                   (int(brick.x), int(brick.y), 
                                    int(brick.width), int(brick.height)))
            
            # Draw score
            font = pygame.font.Font(None, 36)
            score_text = font.render(f"Score: {self.score.points}", True, (255, 255, 255))
            screen.blit(score_text, (10, 10))
            
            pygame.display.flip()
            clock.tick(60)  # 60 FPS
        
        pygame.quit()