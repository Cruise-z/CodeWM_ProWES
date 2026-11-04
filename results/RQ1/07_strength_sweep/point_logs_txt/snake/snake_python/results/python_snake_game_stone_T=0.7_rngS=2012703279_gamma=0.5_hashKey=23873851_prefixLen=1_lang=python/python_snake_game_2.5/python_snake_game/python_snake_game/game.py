"""
Game orchestration module for the Python Snake Game.

This module handles the main game loop, event handling, and coordination
between the snake, food, and collision detection systems.
"""

import pygame
from typing import Tuple, List
from .snake import Snake
from .food import Food
from .collision import Collision


class Game:
    """
    Main game class that orchestrates the Snake game.
    
    This class manages the game state, handles user input, updates game objects,
    and controls the game loop.
    """
    
    def __init__(self, window_width: int = 800, window_height: int = 600,
                 grid_width: int = 20, grid_height: int = 15,
                 segment_size: int = 20) -> None:
        """
        Initialize the Game with specified dimensions and settings.
        
        Args:
            window_width: Width of the game window in pixels
            window_height: Height of the game window in pixels
            grid_width: Number of columns in the game grid
            grid_height: Number of rows in the game grid
            segment_size: Size of each grid cell in pixels
        """
        # Initialize pygame
        pygame.init()
        
        # Store game configuration
        self.window_width = window_width
        self.window_height = window_height
        self.grid_width = grid_width
        self.grid_height = grid_height
        self.segment_size = segment_size
        
        # Create game window
        self.screen = pygame.display.set_mode((window_width, window_height))
        pygame.display.set_caption("Python Snake Game")
        
        # Create game objects
        self.snake = Snake(segment_size=segment_size)
        self.food = Food(grid_width=grid_width, grid_height=grid_height,
                         segment_size=segment_size)
        self.collision = Collision(grid_width=grid_width, grid_height=grid_height,
                                   segment_size=segment_size)
        
        # Game state variables
        self.clock = pygame.time.Clock()
        self.score = 0
        self.game_over = False
        self.running = True
        
    def handle_events(self) -> None:
        """
        Handle user input events.
        
        Processes keyboard input to control snake direction and handle quit events.
        """
        for event in pygame.event.get():
            if event.type == pygame.QUIT:
                self.running = False
                
            elif event.type == pygame.KEYDOWN:
                # Handle arrow key inputs to change snake direction
                if event.key == pygame.K_UP:
                    self.snake.change_direction((0, -1))
                elif event.key == pygame.K_DOWN:
                    self.snake.change_direction((0, 1))
                elif event.key == pygame.K_LEFT:
                    self.snake.change_direction((-1, 0))
                elif event.key == pygame.K_RIGHT:
                    self.snake.change_direction((1, 0))
                    
    def update(self) -> None:
        """
        Update game state.
        
        Moves the snake, checks for collisions, and handles food consumption.
        """
        if self.game_over:
            return
            
        # Move the snake
        self.snake.move()
        
        # Get current snake segments and food position
        snake_segments = self.snake.get_segments()
        food_position = self.food.get_position()
        
        # Check for food collision
        if self.collision.check_food_collision(snake_segments, food_position):
            # Grow the snake and generate new food
            self.snake.grow()
            self.food.generate_food()
            self.score += 10
            
        # Check for boundary collision
        if self.collision.check_boundary_collision(
                snake_segments, self.window_width, self.window_height):
            self.game_over = True
            
        # Check for self collision
        if self.collision.check_self_collision(snake_segments):
            self.game_over = True
            
    def draw(self) -> None:
        """
        Render the game objects on the screen.
        
        Draws the snake, food, and score display.
        """
        # Fill screen with black background
        self.screen.fill((0, 0, 0))
        
        # Draw snake
        for segment in self.snake.get_segments():
            pygame.draw.rect(self.screen, (0, 255, 0),
                            pygame.Rect(segment[0], segment[1],
                                      self.segment_size, self.segment_size))
                            
        # Draw food
        food_pos = self.food.get_position()
        pygame.draw.rect(self.screen, (255, 0, 0),
                        pygame.Rect(food_pos[0], food_pos[1],
                                  self.segment_size, self.segment_size))
                                  
        # Display score
        font = pygame.font.Font(None, 36)
        score_text = font.render(f"Score: {self.score}", True, (255, 255, 255))
        self.screen.blit(score_text, (10, 10))
        
        # Display game over message if applicable
        if self.game_over:
            game_over_font = pygame.font.Font(None, 72)
            game_over_text = game_over_font.render("GAME OVER", True, (255, 255, 255))
            text_rect = game_over_text.get_rect(center=(self.window_width//2,
                                                       self.window_height//2))
            self.screen.blit(game_over_text, text_rect)
            
        # Update display
        pygame.display.flip()
        
    def run_game(self) -> str:
        """
        Run the main game loop.
        
        Controls the flow of the game, handling events, updating state,
        and rendering graphics until the game ends.
        
        Returns:
            str: Status message indicating successful completion or error.
        """
        try:
            # Main game loop
            while self.running:
                # Handle events
                self.handle_events()
                
                # Update game state
                self.update()
                
                # Render graphics
                self.draw()
                
                # Control game speed
                self.clock.tick(10)  # 10 FPS
                
            # Clean up pygame
            pygame.quit()
            return "success"
            
        except Exception as e:
            print(f"An error occurred during game execution: {e}")
            pygame.quit()
            return "error"