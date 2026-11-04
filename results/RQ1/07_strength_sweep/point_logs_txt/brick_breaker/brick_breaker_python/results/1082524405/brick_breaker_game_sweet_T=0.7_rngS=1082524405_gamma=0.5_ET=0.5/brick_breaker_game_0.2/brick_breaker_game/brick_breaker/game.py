"""
Game lifecycle orchestration for the Brick Breaker game.

This module manages the main game loop, coordinating the ball, paddle,
bricks, and score systems to create a complete gaming experience.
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
    
    This class manages the game state, updates game entities, and handles
    the main game loop.
    """

    def __init__(self, screen_width: float = 800.0, screen_height: float = 600.0):
        """
        Initialize the game with default settings.
        
        Args:
            screen_width (float): Width of the game screen, defaults to 800.0
            screen_height (float): Height of the game screen, defaults to 600.0
        """
        # Initialize Pygame
        pygame.init()
        
        # Screen dimensions
        self.screen_width = screen_width
        self.screen_height = screen_height
        
        # Create the game window
        self.screen = pygame.display.set_mode((int(screen_width), int(screen_height)))
        pygame.display.set_caption("Brick Breaker")
        
        # Game clock for consistent frame rate
        self.clock = pygame.time.Clock()
        
        # Game entities
        self.ball = Ball(screen_width / 2, screen_height / 2)
        self.paddle = Paddle(screen_width / 2 - 40, screen_height - 30)
        
        # Create bricks in a grid pattern
        self.bricks: List[Brick] = []
        brick_rows = 5
        brick_cols = 10
        brick_width = 75.0
        brick_height = 20.0
        brick_padding = 5.0
        brick_offset_x = (screen_width - (brick_cols * (brick_width + brick_padding))) / 2
        brick_offset_y = 50.0
        
        for row in range(brick_rows):
            for col in range(brick_cols):
                x = brick_offset_x + col * (brick_width + brick_padding)
                y = brick_offset_y + row * (brick_height + brick_padding)
                self.bricks.append(Brick(x, y, brick_width, brick_height))
        
        # Score system
        self.score = Score()
        
        # Game state flags
        self.running = True
        self.game_over = False
        self.win = False
        
    def handle_events(self) -> None:
        """
        Handle user input events during the game.
        
        Processes keyboard input to move the paddle and quit the game.
        """
        for event in pygame.event.get():
            if event.type == pygame.QUIT:
                self.running = False
                
        # Get pressed keys for continuous movement
        keys = pygame.key.get_pressed()
        if keys[pygame.K_LEFT]:
            self.paddle.move('left', self.screen_width)
        if keys[pygame.K_RIGHT]:
            self.paddle.move('right', self.screen_width)
            
    def update(self) -> None:
        """
        Update game state for one frame.
        
        This includes moving entities, checking collisions, updating score,
        and checking win/lose conditions.
        """
        if self.game_over:
            return
            
        # Move the ball
        self.ball.move()
        
        # Check collisions with walls
        if self.ball.x - self.ball.radius <= 0 or self.ball.x + self.ball.radius >= self.screen_width:
            self.ball.bounce('horizontal')
        if self.ball.y - self.ball.radius <= 0:
            self.ball.bounce('vertical')
            
        # Check collision with paddle
        ball_rect = self.ball.get_rect()
        paddle_rect = self.paddle.get_rect()
        if check_collision(ball_rect, paddle_rect):
            collision_dir = get_collision_direction(ball_rect, paddle_rect)
            self.ball.bounce(collision_dir)
            
        # Check collision with bricks
        for brick in self.bricks:
            if not brick.destroyed:
                brick_rect = brick.get_rect()
                if check_collision(ball_rect, brick_rect):
                    brick.destroy()
                    collision_dir = get_collision_direction(ball_rect, brick_rect)
                    self.ball.bounce(collision_dir)
                    break  # Only process one collision per frame
                    
        # Update score based on destroyed bricks
        self.score.update(self.bricks)
        
        # Check win condition
        if self.score.is_win(self.bricks):
            self.win = True
            self.game_over = True
            
        # Check lose condition
        if self.score.is_loss(self.bricks, self.ball.y, self.screen_height):
            self.game_over = True
            
    def draw(self) -> None:
        """
        Render all game objects to the screen.
        
        Draws the ball, paddle, bricks, and score information.
        """
        # Fill the screen with black
        self.screen.fill((0, 0, 0))
        
        # Draw the ball
        pygame.draw.circle(
            self.screen,
            (255, 255, 255),
            (int(self.ball.x), int(self.ball.y)),
            int(self.ball.radius)
        )
        
        # Draw the paddle
        pygame.draw.rect(
            self.screen,
            (0, 255, 0),
            (
                int(self.paddle.x),
                int(self.paddle.y),
                int(self.paddle.width),
                int(self.paddle.height)
            )
        )
        
        # Draw the bricks
        for brick in self.bricks:
            if not brick.destroyed:
                pygame.draw.rect(
                    self.screen,
                    (255, 0, 0),
                    (
                        int(brick.x),
                        int(brick.y),
                        int(brick.width),
                        int(brick.height)
                    )
                )
                
        # Draw score
        font = pygame.font.Font(None, 36)
        score_text = font.render(f"Score: {self.score.get_score()}", True, (255, 255, 255))
        self.screen.blit(score_text, (10, 10))
        
        # Draw win/lose message
        if self.win:
            win_text = font.render("You Win!", True, (255, 255, 0))
            text_rect = win_text.get_rect(center=(self.screen_width/2, self.screen_height/2))
            self.screen.blit(win_text, text_rect)
        elif self.game_over:
            lose_text = font.render("Game Over", True, (255, 0, 0))
            text_rect = lose_text.get_rect(center=(self.screen_width/2, self.screen_height/2))
            self.screen.blit(lose_text, text_rect)
            
        # Update the display
        pygame.display.flip()
        
    def run(self) -> None:
        """
        Run the main game loop.
        
        This method controls the flow of the game, handling events,
        updating game state, and rendering the display at a consistent frame rate.
        """
        while self.running:
            self.handle_events()
            self.update()
            self.draw()
            self.clock.tick(60)  # 60 FPS
            
        # Clean up Pygame resources
        pygame.quit()