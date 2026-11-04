"""
Game lifecycle orchestration for the Brick Breaker game.

This module manages the main game loop, coordinates the various game entities,
and handles the overall game state management.
"""

import pygame
from typing import List, Tuple
from .ball import Ball
from .paddle import Paddle
from .brick import Brick
from .collision import check_collision, check_paddle_collision, check_wall_collision
from .score import Score


class Game:
    """
    Main game class that orchestrates the Brick Breaker game lifecycle.
    
    This class manages the game state, coordinates the movement of entities,
    handles collisions, and updates the score.
    """
    
    def __init__(self, screen_width: int = 800, screen_height: int = 600) -> None:
        """
        Initialize the Game instance.
        
        Args:
            screen_width: Width of the game screen (default: 800)
            screen_height: Height of the game screen (default: 600)
        """
        self.screen_width: int = screen_width
        self.screen_height: int = screen_height
        
        # Initialize game entities
        self.ball: Ball = Ball(screen_width // 2, screen_height // 2)
        self.paddle: Paddle = Paddle(screen_width // 2, screen_height - 50)
        
        # Create bricks - 10 rows of 8 bricks
        self.bricks: List[Brick] = []
        brick_width = 50
        brick_height = 20
        brick_padding = 5
        start_x = (screen_width - (8 * (brick_width + brick_padding))) // 2
        start_y = 50
        
        for row in range(10):
            for col in range(8):
                x = start_x + col * (brick_width + brick_padding)
                y = start_y + row * (brick_height + brick_padding)
                self.bricks.append(Brick(x, y, brick_width, brick_height))
        
        # Initialize score
        self.score: Score = Score()
        
        # Game state
        self.running: bool = False
        
    def run(self) -> None:
        """
        Run the main game loop.
        
        This method initializes pygame, starts the game loop, and handles
        game events until the game is exited.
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
                    
            # Handle continuous key presses for paddle movement
            keys = pygame.key.get_pressed()
            if keys[pygame.K_LEFT]:
                self.paddle.move(-1)
            if keys[pygame.K_RIGHT]:
                self.paddle.move(1)
                
            # Update game state
            self._update()
            
            # Render everything
            self._render(screen)
            
            # Cap the frame rate
            clock.tick(60)
            
        pygame.quit()
        
    def _update(self) -> None:
        """
        Update the game state for one frame.
        
        This method handles ball movement, collision detection, and game logic.
        """
        # Move the ball
        self.ball.move()
        
        # Check wall collisions
        left_collision, right_collision, top_collision, bottom_collision = \
            check_wall_collision(self.ball, self.screen_width, self.screen_height)
            
        # Handle wall bounces
        if left_collision or right_collision:
            self.ball.bounce('horizontal')
        if top_collision:
            self.ball.bounce('vertical')
        # Note: Bottom collision is handled by loss condition check
            
        # Check paddle collision
        if check_paddle_collision(self.ball, self.paddle):
            self.ball.bounce('vertical')
            
        # Check brick collisions
        for brick in self.bricks[:]:  # Create a copy to safely remove items during iteration
            if check_collision(self.ball, brick):
                brick.destroy()
                self.ball.bounce('vertical')
                self.score.update(10)
                break  # Only handle one collision per frame
                
        # Check for win condition
        if self.score.is_win(len(self.bricks)):
            print("Congratulations! You've won!")
            self.running = False
            
        # Check for loss condition (ball falls below paddle)
        if self.ball.y > self.screen_height:
            print("Game Over! Try again.")
            self.running = False
            
    def _render(self, screen) -> None:
        """
        Render the current game state to the screen.
        
        Args:
            screen: Pygame surface to render to
        """
        # Fill screen with black
        screen.fill((0, 0, 0))
        
        # Draw ball
        pygame.draw.circle(screen, (255, 255, 255), (int(self.ball.x), int(self.ball.y)), self.ball.radius)
        
        # Draw paddle
        paddle_rect = pygame.Rect(int(self.paddle.x), int(self.paddle.y), 
                                 self.paddle.width, self.paddle.height)
        pygame.draw.rect(screen, (255, 255, 255), paddle_rect)
        
        # Draw bricks
        for brick in self.bricks:
            if brick.exists:
                brick_rect = pygame.Rect(int(brick.x), int(brick.y), 
                                       brick.width, brick.height)
                pygame.draw.rect(screen, (255, 0, 0), brick_rect)
                
        # Draw score
        font = pygame.font.Font(None, 36)
        score_text = font.render(f"Score: {self.score.get_value()}", True, (255, 255, 255))
        screen.blit(score_text, (10, 10))
        
        # Update display
        pygame.display.flip()