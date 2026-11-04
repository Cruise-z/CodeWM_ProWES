"""
Game lifecycle orchestration for the Brick Breaker game.

This module manages the main game loop, coordinates game entities,
and handles the overall game state and flow.
"""

import pygame
from typing import List, Optional
from .ball import Ball
from .paddle import Paddle
from .brick import Brick
from .collision import check_collision, handle_ball_brick_collision, handle_ball_paddle_collision, handle_wall_collision
from .score import Score


class Game:
    """
    Main game class that orchestrates the Brick Breaker gameplay.
    
    This class manages the game loop, initializes game entities,
    handles user input, and coordinates interactions between game objects.
    """

    def __init__(self, screen_width: int = 800, screen_height: int = 600) -> None:
        """
        Initialize the game with default settings.
        
        Args:
            screen_width: Width of the game screen (default: 800)
            screen_height: Height of the game screen (default: 600)
        """
        # Initialize pygame
        pygame.init()
        
        # Screen setup
        self.screen_width = screen_width
        self.screen_height = screen_height
        self.screen = pygame.display.set_mode((screen_width, screen_height))
        pygame.display.set_caption("Brick Breaker")
        
        # Game clock for consistent frame rate
        self.clock = pygame.time.Clock()
        
        # Game entities
        self.ball: Ball = Ball(screen_width // 2, screen_height // 2, 10)
        self.paddle: Paddle = Paddle(screen_width // 2 - 40, screen_height - 30, 80, 10)
        
        # Create bricks (5 rows, 10 columns)
        self.bricks: List[Brick] = []
        brick_width = 75
        brick_height = 20
        brick_padding = 5
        start_x = (screen_width - (10 * (brick_width + brick_padding))) // 2
        
        for row in range(5):
            for col in range(10):
                x = start_x + col * (brick_width + brick_padding)
                y = 50 + row * (brick_height + brick_padding)
                # Alternate colors for visual appeal
                colors = [(255, 0, 0), (255, 165, 0), (255, 255, 0), (0, 255, 0), (0, 0, 255)]
                color = colors[row % len(colors)]
                self.bricks.append(Brick(x, y, brick_width, brick_height, color))
        
        # Game state
        self.score: Score = Score()
        self.running: bool = True
        self.game_over: bool = False
        self.win: bool = False
        
    def handle_events(self) -> None:
        """
        Process user input events.
        
        Handles keyboard input for paddle movement and game control.
        """
        for event in pygame.event.get():
            if event.type == pygame.QUIT:
                self.running = False
                
        # Get pressed keys for continuous movement
        keys = pygame.key.get_pressed()
        if keys[pygame.K_LEFT]:
            self.paddle.move(-self.paddle.speed)
        if keys[pygame.K_RIGHT]:
            self.paddle.move(self.paddle.speed)
            
    def update(self) -> None:
        """
        Update game state for one frame.
        
        Moves the ball, checks collisions, updates score, and checks game end conditions.
        """
        if self.game_over:
            return
            
        # Move the ball
        self.ball.move()
        
        # Handle wall collisions
        handle_wall_collision(self.ball)
        
        # Check collision with paddle
        if check_collision(self.ball, self.paddle):
            handle_ball_paddle_collision(self.ball, self.paddle)
            
        # Check collision with bricks
        for brick in self.bricks[:]:  # Create a copy to safely remove during iteration
            if check_collision(self.ball, brick):
                handle_ball_brick_collision(self.ball, brick)
                # Update score when brick is destroyed
                self.score.update(10)
                break  # Only handle first collision per frame
                
        # Check if all bricks are destroyed
        bricks_destroyed = sum(1 for brick in self.bricks if not brick.is_active)
        if self.score.is_win(bricks_destroyed, len(self.bricks)):
            self.win = True
            self.game_over = True
            
        # Check if ball is out of bounds (player loses a life)
        if self.ball.rect.top > self.screen_height:
            # Reset ball position for next life
            self.ball.rect.x = self.screen_width // 2
            self.ball.rect.y = self.screen_height // 2
            # Reset ball velocity
            self.ball.dx = self.ball.speed
            self.ball.dy = -self.ball.speed
            
    def draw(self) -> None:
        """
        Render all game elements to the screen.
        
        Draws the ball, paddle, bricks, and score display.
        """
        # Fill screen with black background
        self.screen.fill((0, 0, 0))
        
        # Draw bricks
        for brick in self.bricks:
            if brick.is_active:
                pygame.draw.rect(self.screen, brick.color, brick.rect)
                
        # Draw paddle
        pygame.draw.rect(self.screen, (255, 255, 255), self.paddle.rect)
        
        # Draw ball
        pygame.draw.circle(self.screen, (255, 255, 255), 
                          (self.ball.rect.centerx, self.ball.rect.centery), 
                          self.ball.radius)
        
        # Draw score
        font = pygame.font.Font(None, 36)
        score_text = font.render(f"Score: {self.score.value}", True, (255, 255, 255))
        self.screen.blit(score_text, (10, 10))
        
        # Draw win/lose message
        if self.game_over:
            font_large = pygame.font.Font(None, 72)
            if self.win:
                text = font_large.render("YOU WIN!", True, (0, 255, 0))
            else:
                text = font_large.render("GAME OVER", True, (255, 0, 0))
            text_rect = text.get_rect(center=(self.screen_width//2, self.screen_height//2))
            self.screen.blit(text, text_rect)
            
        # Update display
        pygame.display.flip()
        
    def run(self) -> None:
        """
        Run the main game loop.
        
        Continues until the game is quit or ends naturally.
        """
        while self.running:
            self.handle_events()
            self.update()
            self.draw()
            self.clock.tick(60)  # Maintain 60 FPS
            
        pygame.quit()