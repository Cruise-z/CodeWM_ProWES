"""
Game lifecycle orchestration for the Brick Breaker game.

This module manages the main game loop, coordinates game entities,
and implements the core game logic including collision handling
and score management.
"""

import pygame
from typing import List, Tuple
from .ball import Ball
from .paddle import Paddle
from .brick import Brick
from .collision import check_collision, handle_ball_collision
from .score import Score


class Game:
    """
    Main game class that orchestrates the Brick Breaker gameplay.
    
    This class manages the game state, updates game entities, handles
    collisions, and controls the main game loop.
    """
    
    def __init__(self, 
                 screen_width: int = 800, 
                 screen_height: int = 600,
                 brick_rows: int = 5,
                 brick_cols: int = 10) -> None:
        """
        Initialize the game with default settings.
        
        Args:
            screen_width: Width of the game screen (default: 800)
            screen_height: Height of the game screen (default: 600)
            brick_rows: Number of rows of bricks (default: 5)
            brick_cols: Number of columns of bricks (default: 10)
        """
        # Screen dimensions
        self.screen_width = screen_width
        self.screen_height = screen_height
        
        # Game entities
        self.ball: Ball = Ball(screen_width // 2, screen_height // 2)
        self.paddle: Paddle = Paddle(screen_width // 2, screen_height - 50)
        
        # Create bricks
        self.bricks: List[Brick] = []
        brick_width = 60.0
        brick_height = 20.0
        brick_padding = 5.0
        start_x = (screen_width - (brick_cols * (brick_width + brick_padding))) // 2
        start_y = 50
        
        for row in range(brick_rows):
            for col in range(brick_cols):
                x = start_x + col * (brick_width + brick_padding)
                y = start_y + row * (brick_height + brick_padding)
                self.bricks.append(Brick(x, y, brick_width, brick_height))
        
        # Game state
        self.score: Score = Score()
        self.lives: int = 3
        self.running: bool = True
        self.game_over: bool = False
        self.won: bool = False
        
        # Pygame setup
        pygame.init()
        self.screen = pygame.display.set_mode((screen_width, screen_height))
        pygame.display.set_caption("Brick Breaker")
        self.clock = pygame.time.Clock()

    def run(self) -> None:
        """
        Run the main game loop.
        
        This method handles the game loop, event processing, updates,
        and rendering until the game ends.
        """
        while self.running:
            # Process events
            for event in pygame.event.get():
                if event.type == pygame.QUIT:
                    self.running = False
                elif event.type == pygame.KEYDOWN:
                    if event.key == pygame.K_ESCAPE:
                        self.running = False
                    elif event.key == pygame.K_r and self.game_over:
                        self.restart_game()
            
            if not self.game_over:
                self.update()
            
            self.render()
            self.clock.tick(60)  # 60 FPS
        
        pygame.quit()

    def update(self) -> None:
        """
        Update game state for one frame.
        
        This method handles player input, updates entity positions,
        checks for collisions, and manages game state.
        """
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
        
        # Ball collision with walls
        if self.ball.x - self.ball.radius <= 0 or self.ball.x + self.ball.radius >= self.screen_width:
            self.ball.bounce(horizontal=True)
        if self.ball.y - self.ball.radius <= 0:
            self.ball.bounce(vertical=True)
        
        # Ball collision with paddle
        if check_collision(self.ball, self.paddle):
            handle_ball_collision(self.ball, self.paddle)
        
        # Ball collision with bricks
        bricks_to_remove = []
        for brick in self.bricks:
            if brick.exists and check_collision(self.ball, brick):
                handle_ball_collision(self.ball, brick)
                brick.destroy()
                bricks_to_remove.append(brick)
                self.score.update(10)
        
        # Remove destroyed bricks
        for brick in bricks_to_remove:
            self.bricks.remove(brick)
        
        # Check if ball is out of bounds (lose a life)
        if self.ball.y > self.screen_height:
            self.lives -= 1
            if self.lives <= 0:
                self.game_over = True
            else:
                # Reset ball position
                self.ball.x = self.screen_width // 2
                self.ball.y = self.screen_height // 2
                self.ball.dx = 5.0
                self.ball.dy = -5.0
        
        # Check win condition
        if len([b for b in self.bricks if b.exists]) == 0:
            self.won = True
            self.game_over = True

    def render(self) -> None:
        """
        Render the game state to the screen.
        
        This method draws all game entities and UI elements.
        """
        # Clear screen
        self.screen.fill((0, 0, 0))
        
        # Draw paddle
        pygame.draw.rect(self.screen, (255, 255, 255), 
                        (self.paddle.x, self.paddle.y, self.paddle.width, self.paddle.height))
        
        # Draw ball
        pygame.draw.circle(self.screen, (255, 255, 255), 
                          (int(self.ball.x), int(self.ball.y)), int(self.ball.radius))
        
        # Draw bricks
        for brick in self.bricks:
            if brick.exists:
                pygame.draw.rect(self.screen, (255, 0, 0), 
                               (brick.x, brick.y, brick.width, brick.height))
        
        # Draw score
        font = pygame.font.Font(None, 36)
        score_text = font.render(f"Score: {self.score.value}", True, (255, 255, 255))
        self.screen.blit(score_text, (10, 10))
        
        # Draw lives
        lives_text = font.render(f"Lives: {self.lives}", True, (255, 255, 255))
        self.screen.blit(lives_text, (10, 50))
        
        # Draw game over message
        if self.game_over:
            if self.won:
                game_over_text = font.render("You Win! Press R to restart", True, (0, 255, 0))
            else:
                game_over_text = font.render("Game Over! Press R to restart", True, (255, 0, 0))
            text_rect = game_over_text.get_rect(center=(self.screen_width//2, self.screen_height//2))
            self.screen.blit(game_over_text, text_rect)
        
        pygame.display.flip()

    def restart_game(self) -> None:
        """
        Restart the game with initial state.
        """
        # Reinitialize game entities
        self.ball = Ball(self.screen_width // 2, self.screen_height // 2)
        self.paddle = Paddle(self.screen_width // 2, self.screen_height - 50)
        
        # Recreate bricks
        self.bricks = []
        brick_width = 60.0
        brick_height = 20.0
        brick_padding = 5.0
        start_x = (self.screen_width - (10 * (brick_width + brick_padding))) // 2
        start_y = 50
        
        for row in range(5):
            for col in range(10):
                x = start_x + col * (brick_width + brick_padding)
                y = start_y + row * (brick_height + brick_padding)
                self.bricks.append(Brick(x, y, brick_width, brick_height))
        
        # Reset game state
        self.score.reset()
        self.lives = 3
        self.game_over = False
        self.won = False