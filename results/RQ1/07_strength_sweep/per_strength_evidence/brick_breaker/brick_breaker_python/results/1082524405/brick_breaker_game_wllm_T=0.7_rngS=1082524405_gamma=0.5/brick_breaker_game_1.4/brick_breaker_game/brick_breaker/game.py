"""
Game lifecycle orchestration for the Brick Breaker game.

This module manages the main game loop, coordinates game entities,
and implements the core game logic including collision handling
and scoring.
"""

import pygame
from typing import List, Optional
from .ball import Ball
from .paddle import Paddle
from .brick import Brick
from .collision import check_collision, check_brick_collision
from .score import Score


class Game:
    """
    Main game class that orchestrates the Brick Breaker gameplay.
    
    This class manages the game state, updates game entities, handles
    collisions, and controls the main game loop.
    """
    
    def __init__(self, screen_width: int = 800, screen_height: int = 600) -> None:
        """
        Initialize the game with default screen dimensions.
        
        Args:
            screen_width: Width of the game screen
            screen_height: Height of the game screen
        """
        self.screen_width: int = screen_width
        self.screen_height: int = screen_height
        
        # Initialize game entities
        self.ball: Ball = Ball(
            x=screen_width // 2,
            y=screen_height // 2,
            dx=5.0,
            dy=-5.0
        )
        
        self.paddle: Paddle = Paddle(
            x=screen_width // 2 - 40,
            y=screen_height - 50,
            width=80,
            height=10
        )
        
        # Create bricks - 10 rows of 8 bricks
        self.bricks: List[Brick] = []
        brick_width = 75
        brick_height = 20
        brick_padding = 5
        start_x = (screen_width - (8 * (brick_width + brick_padding))) // 2
        
        for row in range(10):
            for col in range(8):
                brick_x = start_x + col * (brick_width + brick_padding)
                brick_y = 50 + row * (brick_height + brick_padding)
                self.bricks.append(Brick(brick_x, brick_y, brick_width, brick_height))
        
        # Initialize score
        self.score: Score = Score()
        self.score.set_total_bricks(len(self.bricks))
        
        # Game state
        self.running: bool = True
        self.clock: pygame.time.Clock = pygame.time.Clock()
        
    def handle_events(self) -> None:
        """
        Handle pygame events including quitting and paddle movement.
        """
        for event in pygame.event.get():
            if event.type == pygame.QUIT:
                self.running = False
    
    def update_paddle(self) -> None:
        """
        Update the paddle position based on keyboard input.
        """
        keys = pygame.key.get_pressed()
        if keys[pygame.K_LEFT]:
            self.paddle.move(-self.paddle.speed)
        if keys[pygame.K_RIGHT]:
            self.paddle.move(self.paddle.speed)
            
        # Keep paddle within screen bounds
        if self.paddle.x < 0:
            self.paddle.x = 0
        if self.paddle.x + self.paddle.width > self.screen_width:
            self.paddle.x = self.screen_width - self.paddle.width
    
    def update_ball(self) -> None:
        """
        Update the ball position and handle wall collisions.
        """
        # Move the ball
        self.ball.move()
        
        # Wall collisions (left/right)
        if self.ball.x - self.ball.radius <= 0 or self.ball.x + self.ball.radius >= self.screen_width:
            self.ball.bounce(horizontal=True)
            
        # Wall collisions (top)
        if self.ball.y - self.ball.radius <= 0:
            self.ball.bounce(vertical=True)
            
        # Bottom boundary - lose condition (simplified)
        if self.ball.y + self.ball.radius >= self.screen_height:
            self.running = False
    
    def check_collisions(self) -> None:
        """
        Check for collisions between the ball and other game entities.
        """
        # Ball-paddle collision
        if check_collision(self.ball, self.paddle):
            self.ball.bounce(vertical=True)
            
        # Ball-brick collisions
        for brick in self.bricks[:]:  # Iterate over a copy to allow removal
            if brick.exists and check_brick_collision(self.ball, brick):
                brick.destroy()
                self.score.increment_bricks_destroyed()
                self.score.update(10)
                self.ball.bounce(vertical=True)
                
                # Check for win condition
                if self.score.is_win():
                    self.running = False
    
    def run(self) -> None:
        """
        Run the main game loop.
        
        This method initializes pygame, runs the game loop, and handles
        cleanup when the game ends.
        """
        pygame.init()
        screen = pygame.display.set_mode((self.screen_width, self.screen_height))
        pygame.display.set_caption("Brick Breaker")
        
        while self.running:
            self.handle_events()
            self.update_paddle()
            self.update_ball()
            self.check_collisions()
            
            # Draw everything
            screen.fill((0, 0, 0))  # Clear screen with black
            
            # Draw ball
            pygame.draw.circle(
                screen, 
                (255, 255, 255), 
                (int(self.ball.x), int(self.ball.y)), 
                self.ball.radius
            )
            
            # Draw paddle
            pygame.draw.rect(
                screen,
                (255, 255, 255),
                (int(self.paddle.x), int(self.paddle.y), int(self.paddle.width), int(self.paddle.height))
            )
            
            # Draw bricks
            for brick in self.bricks:
                if brick.exists:
                    pygame.draw.rect(
                        screen,
                        (255, 0, 0),
                        (int(brick.x), int(brick.y), int(brick.width), int(brick.height))
                    )
            
            # Display score
            font = pygame.font.Font(None, 36)
            score_text = font.render(f"Score: {self.score.value}", True, (255, 255, 255))
            screen.blit(score_text, (10, 10))
            
            pygame.display.flip()
            self.clock.tick(60)
        
        pygame.quit()