"""
Game lifecycle orchestration for the Brick Breaker game.

This module coordinates the game's main loop, managing the ball, paddle,
bricks, and score while handling game state transitions.
"""

import pygame
from typing import List, Tuple
from .ball import Ball
from .paddle import Paddle
from .brick import Brick
from .collision import check_collision, get_collision_direction
from .score import Score


class Game:
    """
    Main game class that orchestrates the Brick Breaker gameplay.
    
    This class manages the game loop, updates game entities, handles
    collisions, and determines game state (win/lose).
    """

    def __init__(self, screen_width: int = 800, screen_height: int = 600):
        """
        Initialize the game with default settings.
        
        Args:
            screen_width (int): Width of the game window, defaults to 800
            screen_height (int): Height of the game window, defaults to 600
        """
        # Initialize Pygame
        pygame.init()
        
        # Screen setup
        self.screen_width = screen_width
        self.screen_height = screen_height
        self.screen = pygame.display.set_mode((screen_width, screen_height))
        pygame.display.set_caption("Brick Breaker")
        
        # Game entities
        self.ball = Ball(screen_width // 2, screen_height // 2)
        self.paddle = Paddle(screen_width // 2 - 40, screen_height - 30)
        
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
                self.bricks.append(Brick(x, y, brick_width, brick_height))
        
        # Game state
        self.score = Score()
        self.running = True
        self.clock = pygame.time.Clock()
        
    def run(self) -> None:
        """
        Run the main game loop.
        
        This method handles event processing, updating game state,
        rendering the game, and managing game flow until the game ends.
        """
        while self.running:
            # Handle events
            for event in pygame.event.get():
                if event.type == pygame.QUIT:
                    self.running = False
                    
            # Handle continuous key presses for paddle movement
            keys = pygame.key.get_pressed()
            if keys[pygame.K_LEFT]:
                self.paddle.move('left', self.screen_width)
            if keys[pygame.K_RIGHT]:
                self.paddle.move('right', self.screen_width)
                
            # Update game state
            self.update()
            
            # Render everything
            self.render()
            
            # Control game speed
            self.clock.tick(60)
            
        # Quit Pygame when game ends
        pygame.quit()
        
    def update(self) -> None:
        """
        Update all game entities and handle collisions.
        
        This method moves the ball, checks for collisions with walls,
        paddle, bricks, and updates the score accordingly.
        """
        # Move the ball
        self.ball.move()
        
        # Check for wall collisions (left/right)
        if self.ball.x - self.ball.radius <= 0 or self.ball.x + self.ball.radius >= self.screen_width:
            self.ball.bounce('horizontal')
            
        # Check for ceiling collision
        if self.ball.y - self.ball.radius <= 0:
            self.ball.bounce('vertical')
            
        # Check for floor collision (lose a life)
        if self.ball.y + self.ball.radius >= self.screen_height:
            self.score.lose_life()
            # Reset ball position
            self.ball.x = self.screen_width // 2
            self.ball.y = self.screen_height // 2
            self.ball.dx = 5.0
            self.ball.dy = -5.0
            
        # Check for paddle collision
        ball_rect = self.ball.get_rect()
        paddle_rect = self.paddle.get_rect()
        
        if check_collision(ball_rect, paddle_rect):
            collision_dir = get_collision_direction(ball_rect, paddle_rect)
            self.ball.bounce(collision_dir)
            
        # Check for brick collisions
        for brick in self.bricks:
            if not brick.destroyed:
                brick_rect = brick.get_rect()
                if check_collision(ball_rect, brick_rect):
                    brick.destroy()
                    collision_dir = get_collision_direction(ball_rect, brick_rect)
                    self.ball.bounce(collision_dir)
                    break  # Only process one collision per frame
                    
        # Update score
        self.score.update(self.bricks)
        
    def render(self) -> None:
        """
        Render all game elements to the screen.
        
        This method clears the screen and draws the ball, paddle,
        bricks, and score information.
        """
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
            (0, 255, 0),
            self.paddle.get_rect()
        )
        
        # Draw bricks
        for brick in self.bricks:
            if not brick.destroyed:
                pygame.draw.rect(
                    self.screen,
                    (255, 0, 0),
                    brick.get_rect()
                )
                
        # Draw score
        font = pygame.font.Font(None, 36)
        score_text = font.render(f"Score: {self.score.get_score()}", True, (255, 255, 255))
        lives_text = font.render(f"Lives: {self.score.get_lives()}", True, (255, 255, 255))
        self.screen.blit(score_text, (10, 10))
        self.screen.blit(lives_text, (10, 50))
        
        # Update display
        pygame.display.flip()