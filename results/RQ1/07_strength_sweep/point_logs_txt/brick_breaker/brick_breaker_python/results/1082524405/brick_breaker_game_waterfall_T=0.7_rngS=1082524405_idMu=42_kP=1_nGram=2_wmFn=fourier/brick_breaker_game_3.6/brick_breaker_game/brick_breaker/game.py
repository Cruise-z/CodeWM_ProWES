"""
Game lifecycle orchestration for the brick breaker game.

This module manages the main game loop, initializes game entities,
and coordinates the interactions between game components.
"""

import pygame
from typing import List, Optional
from .ball import Ball
from .paddle import Paddle
from .brick import Brick
from .collision import check_collision
from .score import Score


class Game:
    """
    Main game class that orchestrates the brick breaker gameplay.
    
    This class manages the game loop, initializes game objects,
    and handles the coordination between different game components.
    """

    def __init__(self, screen_width: int = 800, screen_height: int = 600) -> None:
        """
        Initialize the game with default screen dimensions.
        
        Args:
            screen_width: Width of the game screen (default: 800)
            screen_height: Height of the game screen (default: 600)
        """
        self.screen_width = screen_width
        self.screen_height = screen_height
        self.screen = None
        self.clock = None
        
        # Initialize game entities
        self.ball = None
        self.paddle = None
        self.bricks = []
        self.score = None
        
        # Game state
        self.running = False
        
    def initialize_game_objects(self) -> None:
        """Initialize all game objects including ball, paddle, and bricks."""
        # Initialize ball
        ball_radius = 10
        self.ball = Ball(
            x=self.screen_width // 2,
            y=self.screen_height // 2,
            radius=ball_radius
        )
        
        # Initialize paddle
        paddle_width = 100
        paddle_height = 15
        self.paddle = Paddle(
            x=(self.screen_width - paddle_width) // 2,
            y=self.screen_height - 50,
            width=paddle_width,
            height=paddle_height
        )
        
        # Initialize bricks
        brick_rows = 5
        brick_cols = 10
        brick_width = 75
        brick_height = 20
        brick_padding = 5
        brick_offset_x = 50
        brick_offset_y = 50
        
        self.bricks.clear()
        for row in range(brick_rows):
            for col in range(brick_cols):
                brick_x = brick_offset_x + col * (brick_width + brick_padding)
                brick_y = brick_offset_y + row * (brick_height + brick_padding)
                brick = Brick(brick_x, brick_y, brick_width, brick_height, 10)
                self.bricks.append(brick)
                
        # Initialize score
        self.score = Score()
        self.score.set_total_bricks(len(self.bricks))
        
    def setup_display(self) -> None:
        """Set up the Pygame display window."""
        pygame.init()
        self.screen = pygame.display.set_mode((self.screen_width, self.screen_height))
        pygame.display.set_caption("Brick Breaker")
        self.clock = pygame.time.Clock()
        
    def handle_input(self) -> None:
        """Handle player input for paddle movement."""
        keys = pygame.key.get_pressed()
        direction = 0
        if keys[pygame.K_LEFT]:
            direction = -1
        elif keys[pygame.K_RIGHT]:
            direction = 1
            
        self.paddle.move(direction)
        
        # Keep paddle within screen bounds
        if self.paddle.x < 0:
            self.paddle.x = 0
        if self.paddle.x + self.paddle.width > self.screen_width:
            self.paddle.x = self.screen_width - self.paddle.width
            
    def update_game_state(self) -> None:
        """Update the game state including ball movement and collision detection."""
        # Move the ball
        self.ball.move()
        
        # Handle wall collisions
        if self.ball.x - self.ball.radius <= 0 or self.ball.x + self.ball.radius >= self.screen_width:
            self.ball.bounce(horizontal=True)
        if self.ball.y - self.ball.radius <= 0:
            self.ball.bounce(vertical=True)
            
        # Handle paddle collision
        if check_collision(self.ball, self.paddle):
            self.ball.bounce(vertical=True)
            
        # Handle brick collisions
        for brick in self.bricks:
            if not brick.is_destroyed() and check_collision(self.ball, brick):
                brick.destroy()
                self.ball.bounce(vertical=True)
                break  # Only one collision per frame
                
        # Check if ball went below the paddle (lose condition)
        if self.ball.y > self.screen_height:
            # For simplicity, we'll just end the game here
            self.running = False
            
        # Update score
        self.score.update(self.bricks)
        
    def render(self) -> None:
        """Render all game objects to the screen."""
        # Clear screen
        self.screen.fill((0, 0, 0))
        
        # Draw ball
        pygame.draw.circle(
            self.screen, 
            (255, 255, 255), 
            (int(self.ball.x), int(self.ball.y)), 
            int(self.ball.radius)
        )
        
        # Draw paddle
        pygame.draw.rect(
            self.screen,
            (255, 255, 255),
            (int(self.paddle.x), int(self.paddle.y), int(self.paddle.width), int(self.paddle.height))
        )
        
        # Draw bricks
        for brick in self.bricks:
            if not brick.is_destroyed():
                pygame.draw.rect(
                    self.screen,
                    (255, 0, 0),
                    (int(brick.x), int(brick.y), int(brick.width), int(brick.height))
                )
                
        # Draw score
        font = pygame.font.Font(None, 36)
        score_text = font.render(f"Score: {self.score.get_score()}", True, (255, 255, 255))
        self.screen.blit(score_text, (10, 10))
        
        # Draw win/lose message if game ended
        if not self.running:
            if self.score.is_winner():
                message = "You Win!"
            else:
                message = "Game Over"
                
            text = font.render(message, True, (255, 255, 255))
            text_rect = text.get_rect(center=(self.screen_width//2, self.screen_height//2))
            self.screen.blit(text, text_rect)
            
        pygame.display.flip()
        
    def run(self) -> None:
        """
        Run the main game loop.
        
        This method initializes the game, enters the main loop,
        and handles game events until the game ends.
        """
        self.setup_display()
        self.initialize_game_objects()
        self.running = True
        
        while self.running:
            # Handle events
            for event in pygame.event.get():
                if event.type == pygame.QUIT:
                    self.running = False
                    
            # Handle input
            self.handle_input()
            
            # Update game state
            self.update_game_state()
            
            # Render everything
            self.render()
            
            # Control game speed
            self.clock.tick(60)
            
        pygame.quit()