"""
Game orchestration module for the Python Snake Game.

This module implements the main game loop and orchestrates the
interaction between the snake, food, and collision detection systems.
"""

from typing import Tuple, Optional
import pygame
from .snake import Snake
from .food import Food
from .collision import Collision


class Game:
    """
    Main game class that orchestrates the Snake game lifecycle.
    
    This class manages the game state, updates game objects, and
    controls the main game loop.
    """
    
    def __init__(self, screen_width: int = 800, screen_height: int = 600,
                 grid_width: int = 40, grid_height: int = 30,
                 segment_size: int = 20) -> None:
        """
        Initialize the game with specified dimensions and settings.
        
        Args:
            screen_width: Width of the game window in pixels
            screen_height: Height of the game window in pixels
            grid_width: Number of horizontal grid cells
            grid_height: Number of vertical grid cells
            segment_size: Size of each grid cell in pixels
        """
        # Game configuration
        self.screen_width = screen_width
        self.screen_height = screen_height
        self.grid_width = grid_width
        self.grid_height = grid_height
        self.segment_size = segment_size
        
        # Initialize game objects
        self.snake = Snake(
            initial_position=(grid_width // 2 * segment_size,
                             grid_height // 2 * segment_size),
            segment_size=segment_size
        )
        self.food = Food(grid_width, grid_height, segment_size)
        self.collision = Collision(grid_width, grid_height, segment_size)
        
        # Game state
        self.running = False
        self.score = 0
        self.game_over = False
        
        # Pygame setup
        self.screen = None
        self.clock = None
        
    def run_game(self) -> str:
        """
        Run the main game loop.
        
        Initializes Pygame, sets up the game window, and runs the
        main game loop until the game is exited.
        
        Returns:
            A string indicating the game result ("game_over" or "quit")
        """
        # Initialize Pygame
        pygame.init()
        
        # Setup display
        self.screen = pygame.display.set_mode((self.screen_width, self.screen_height))
        pygame.display.set_caption("Python Snake Game")
        self.clock = pygame.time.Clock()
        
        # Set up game state
        self.running = True
        self.game_over = False
        self.score = 0
        
        # Main game loop
        while self.running:
            # Handle events
            for event in pygame.event.get():
                if event.type == pygame.QUIT:
                    self.running = False
                elif event.type == pygame.KEYDOWN:
                    if not self.game_over:
                        # Handle snake direction changes
                        if event.key == pygame.K_UP:
                            self.snake.change_direction((0, -1))
                        elif event.key == pygame.K_DOWN:
                            self.snake.change_direction((0, 1))
                        elif event.key == pygame.K_LEFT:
                            self.snake.change_direction((-1, 0))
                        elif event.key == pygame.K_RIGHT:
                            self.snake.change_direction((1, 0))
                    else:
                        # Restart game on spacebar after game over
                        if event.key == pygame.K_SPACE:
                            self.restart_game()
            
            if not self.game_over:
                # Update game state
                self.update()
            
            # Render everything
            self.render()
            
            # Control game speed
            self.clock.tick(10)  # 10 FPS for snake movement
        
        # Clean up
        pygame.quit()
        return "quit" if not self.game_over else "game_over"
    
    def update(self) -> None:
        """
        Update the game state for one frame.
        
        This method handles snake movement, collision detection,
        and food consumption logic.
        """
        # Move the snake
        self.snake.move()
        
        # Check for boundary collisions
        head_position = self.snake.get_head_position()
        if self.collision.check_boundary_collision(head_position):
            self.game_over = True
            return
        
        # Check for self-collisions
        if self.snake.check_collision_with_self():
            self.game_over = True
            return
        
        # Check for food collision
        if self.collision.check_collision(head_position, self.food.get_position()):
            # Grow the snake
            self.snake.grow()
            
            # Increase score
            self.score += 10
            
            # Generate new food
            self.food.generate_food()
    
    def render(self) -> None:
        """
        Render the current game state to the screen.
        
        Draws the snake, food, and score onto the game window.
        """
        # Fill the screen with black
        self.screen.fill((0, 0, 0))
        
        # Draw food
        food_pos = self.food.get_position()
        pygame.draw.rect(self.screen, (255, 0, 0), 
                        (food_pos[0], food_pos[1], 
                         self.segment_size, self.segment_size))
        
        # Draw snake
        for segment in self.snake.segments:
            pygame.draw.rect(self.screen, (0, 255, 0),
                           (segment[0], segment[1],
                            self.segment_size, self.segment_size))
        
        # Draw score
        font = pygame.font.Font(None, 36)
        score_text = font.render(f"Score: {self.score}", True, (255, 255, 255))
        self.screen.blit(score_text, (10, 10))
        
        # Draw game over message if needed
        if self.game_over:
            game_over_font = pygame.font.Font(None, 72)
            game_over_text = game_over_font.render("GAME OVER", True, (255, 255, 255))
            restart_font = pygame.font.Font(None, 36)
            restart_text = restart_font.render("Press SPACE to restart", True, (255, 255, 255))
            
            # Center the text
            game_over_rect = game_over_text.get_rect(center=(self.screen_width//2, self.screen_height//2 - 30))
            restart_rect = restart_text.get_rect(center=(self.screen_width//2, self.screen_height//2 + 30))
            
            self.screen.blit(game_over_text, game_over_rect)
            self.screen.blit(restart_text, restart_rect)
        
        # Update the display
        pygame.display.flip()
    
    def restart_game(self) -> None:
        """
        Restart the game with initial state.
        
        Resets the snake position, score, and generates new food.
        """
        # Reset game state
        self.snake = Snake(
            initial_position=(self.grid_width // 2 * self.segment_size,
                             self.grid_height // 2 * self.segment_size),
            segment_size=self.segment_size
        )
        self.food.generate_food()
        self.score = 0
        self.game_over = False