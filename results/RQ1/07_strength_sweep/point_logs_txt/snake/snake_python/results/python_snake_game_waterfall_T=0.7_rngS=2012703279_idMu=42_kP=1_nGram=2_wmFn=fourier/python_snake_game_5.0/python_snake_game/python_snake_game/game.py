"""
Game orchestration module for the Snake Game.

This module implements the main game loop and coordinates between
the snake, food, and collision detection components.
"""

import pygame
from typing import Optional, Tuple
from .snake import Snake
from .food import Food
from .collision import Collision


class Game:
    """
    Main game class that orchestrates the Snake Game.
    
    This class manages the game state, handles user input, updates game objects,
    and determines game outcomes.
    """
    
    def __init__(self, screen_width: int = 800, screen_height: int = 600, 
                 segment_size: int = 20, initial_snake_length: int = 3):
        """
        Initialize a new Game instance.
        
        Args:
            screen_width: The width of the game screen.
            screen_height: The height of the game screen.
            segment_size: The width and height of each snake segment.
            initial_snake_length: The initial length of the snake.
        """
        # Initialize Pygame
        pygame.init()
        
        # Screen dimensions
        self.screen_width = screen_width
        self.screen_height = screen_height
        self.segment_size = segment_size
        
        # Create the game window
        self.screen = pygame.display.set_mode((screen_width, screen_height))
        pygame.display.set_caption("Snake Game")
        
        # Clock for controlling frame rate
        self.clock = pygame.time.Clock()
        
        # Initialize game objects
        self.snake = Snake(
            initial_position=(screen_width // 2, screen_height // 2),
            segment_size=segment_size,
            initial_length=initial_snake_length
        )
        self.food = Food(screen_width, screen_height, segment_size)
        
        # Game state
        self.running = True
        self.game_over = False
        self.score = 0
        
        # Colors
        self.BLACK = (0, 0, 0)
        self.WHITE = (255, 255, 255)
        self.GREEN = (0, 255, 0)
        self.RED = (255, 0, 0)
    
    def handle_input(self) -> None:
        """
        Handle user input events.
        
        Processes keyboard input to change snake direction and handle game control.
        """
        for event in pygame.event.get():
            if event.type == pygame.QUIT:
                self.running = False
            elif event.type == pygame.KEYDOWN:
                if not self.game_over:
                    # Handle arrow key inputs to change snake direction
                    if event.key == pygame.K_UP:
                        self.snake.change_direction((0, -1))
                    elif event.key == pygame.K_DOWN:
                        self.snake.change_direction((0, 1))
                    elif event.key == pygame.K_LEFT:
                        self.snake.change_direction((-1, 0))
                    elif event.key == pygame.K_RIGHT:
                        self.snake.change_direction((1, 0))
                else:
                    # Reset game on spacebar after game over
                    if event.key == pygame.K_SPACE:
                        self.reset_game()
    
    def update(self) -> None:
        """
        Update game state.
        
        Updates snake position, checks for collisions, and handles food consumption.
        """
        if self.game_over:
            return
            
        # Move the snake
        self.snake.move()
        
        # Check for collisions
        snake_head = self.snake.get_head()
        food_position = self.food.get_position()
        
        # Check snake-food collision
        if Collision.check_snake_food_collision(snake_head, food_position):
            # Grow snake and generate new food
            self.snake.grow()
            self.food.generate_food()
            self.score += 10
            
        # Check snake-boundary collision
        if Collision.check_snake_boundary_collision(
            snake_head, 
            self.screen_width, 
            self.screen_height, 
            self.segment_size
        ):
            self.game_over = True
            
        # Check snake-self collision
        if Collision.check_snake_self_collision(
            self.snake.get_segments(), 
            self.segment_size
        ):
            self.game_over = True
    
    def draw(self) -> None:
        """
        Draw all game elements to the screen.
        
        Renders the snake, food, and score display.
        """
        # Fill the screen with black
        self.screen.fill(self.BLACK)
        
        # Draw snake
        for segment in self.snake.get_segments():
            pygame.draw.rect(self.screen, self.GREEN, segment)
        
        # Draw food
        pygame.draw.rect(self.screen, self.RED, self.food.get_position())
        
        # Draw score
        font = pygame.font.Font(None, 36)
        score_text = font.render(f"Score: {self.score}", True, self.WHITE)
        self.screen.blit(score_text, (10, 10))
        
        # Draw game over message if needed
        if self.game_over:
            game_over_font = pygame.font.Font(None, 72)
            game_over_text = game_over_font.render("GAME OVER", True, self.WHITE)
            restart_font = pygame.font.Font(None, 36)
            restart_text = restart_font.render("Press SPACE to restart", True, self.WHITE)
            
            # Center the text on screen
            game_over_rect = game_over_text.get_rect(center=(self.screen_width//2, self.screen_height//2 - 50))
            restart_rect = restart_text.get_rect(center=(self.screen_width//2, self.screen_height//2 + 50))
            
            self.screen.blit(game_over_text, game_over_rect)
            self.screen.blit(restart_text, restart_rect)
        
        # Update the display
        pygame.display.flip()
    
    def reset_game(self) -> None:
        """
        Reset the game to its initial state.
        
        Resets the snake, food, score, and game over state.
        """
        self.snake = Snake(
            initial_position=(self.screen_width // 2, self.screen_height // 2),
            segment_size=self.segment_size,
            initial_length=3
        )
        self.food.generate_food()
        self.game_over = False
        self.score = 0
    
    def run_game(self) -> Optional[str]:
        """
        Run the main game loop.
        
        Controls the flow of the game including input handling, updating, and rendering.
        
        Returns:
            Optional[str]: Game result status or None if game exits normally.
        """
        while self.running:
            # Handle user input
            self.handle_input()
            
            # Update game state
            self.update()
            
            # Draw everything
            self.draw()
            
            # Control the frame rate
            self.clock.tick(10)  # 10 FPS for snake movement speed
            
        # Clean up
        pygame.quit()
        return None