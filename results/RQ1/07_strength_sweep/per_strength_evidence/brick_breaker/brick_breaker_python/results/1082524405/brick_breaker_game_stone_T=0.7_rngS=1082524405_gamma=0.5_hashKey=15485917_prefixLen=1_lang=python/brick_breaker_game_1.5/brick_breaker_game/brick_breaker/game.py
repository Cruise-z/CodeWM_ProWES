"""
Game lifecycle orchestration for the brick breaker game.

This module manages the main game loop, initializes game components,
and coordinates the interaction between game entities.
"""

import pygame
from typing import List, Tuple
from .ball import Ball
from .paddle import Paddle
from .brick import Brick
from .collision import check_collision
from .score import Score


class Game:
    """
    Main game class that orchestrates the brick breaker gameplay.
    
    This class manages the game loop, initializes all game components,
    and handles the interaction between the ball, paddle, bricks, and score.
    """

    def __init__(self, screen_width: int = 800, screen_height: int = 600):
        """
        Initialize the game with default screen size and components.
        
        Args:
            screen_width: Width of the game screen (default: 800)
            screen_height: Height of the game screen (default: 600)
        """
        self.screen_width = screen_width
        self.screen_height = screen_height
        
        # Initialize game components
        self.ball = Ball(screen_width // 2, screen_height // 2)
        self.paddle = Paddle(screen_width // 2 - 50, screen_height - 50)
        
        # Create bricks - 10 rows of 8 bricks
        self.bricks: List[Brick] = []
        brick_width = 75
        brick_height = 20
        brick_padding = 5
        start_x = (screen_width - (8 * (brick_width + brick_padding))) // 2
        start_y = 50
        
        for row in range(10):
            for col in range(8):
                x = start_x + col * (brick_width + brick_padding)
                y = start_y + row * (brick_height + brick_padding)
                self.bricks.append(Brick(x, y, brick_width, brick_height))
        
        self.score = Score()
        
        # Game state
        self.running = False
        self.game_over = False
        self.win = False

    def run(self) -> None:
        """
        Run the main game loop.
        
        Initializes pygame, handles events, updates game state, and renders
        the game until the player wins or loses.
        """
        pygame.init()
        
        # Set up the display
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
                self.paddle.move('left')
            if keys[pygame.K_RIGHT]:
                self.paddle.move('right')
            
            # Update game state if not game over
            if not self.game_over:
                self._update_game_state()
            
            # Render everything
            screen.fill((0, 0, 0))  # Clear screen with black
            self._render(screen)
            pygame.display.flip()
            clock.tick(60)  # 60 FPS
        
        pygame.quit()

    def _update_game_state(self) -> None:
        """
        Update the game state including ball movement and collision detection.
        
        This method handles ball movement, collision detection with walls,
        paddle, and bricks, and updates the score accordingly.
        """
        # Move the ball
        self.ball.move()
        
        # Check wall collisions
        if self.ball.x - self.ball.radius <= 0 or self.ball.x + self.ball.radius >= self.screen_width:
            self.ball.bounce('horizontal')
        if self.ball.y - self.ball.radius <= 0:
            self.ball.bounce('vertical')
        
        # Check if ball falls below screen (lose condition)
        if self.ball.y > self.screen_height:
            self.game_over = True
            return
        
        # Check paddle collision
        if check_collision(self.ball, self.paddle):
            self.ball.bounce('vertical')
        
        # Check brick collisions
        bricks_to_destroy = []
        for brick in self.bricks:
            if brick.is_active and check_collision(self.ball, brick):
                bricks_to_destroy.append(brick)
                self.ball.bounce('both')
                self.score.update(10)
        
        # Destroy collided bricks
        for brick in bricks_to_destroy:
            brick.destroy()
        
        # Check win condition
        active_bricks = sum(1 for brick in self.bricks if brick.is_active)
        if self.score.is_win(len(self.bricks) - active_bricks, len(self.bricks)):
            self.win = True
            self.game_over = True
        
        # Check lose condition (ball falls off screen)
        if self.score.is_loss(1):  # Simplified - assuming one ball
            self.game_over = True

    def _render(self, screen) -> None:
        """
        Render all game elements to the screen.
        
        Args:
            screen: Pygame surface to draw on
        """
        # Draw ball
        pygame.draw.circle(screen, (255, 255, 255), (int(self.ball.x), int(self.ball.y)), int(self.ball.radius))
        
        # Draw paddle
        pygame.draw.rect(screen, (255, 255, 255), 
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
        
        # Draw win/lose message
        if self.win:
            win_text = font.render("You Win!", True, (0, 255, 0))
            screen.blit(win_text, (self.screen_width // 2 - 50, self.screen_height // 2))
        elif self.game_over:
            lose_text = font.render("Game Over", True, (255, 0, 0))
            screen.blit(lose_text, (self.screen_width // 2 - 70, self.screen_height // 2))