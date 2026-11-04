"""
Game orchestration module for the Python Snake Game.

This module implements the main game loop and orchestrates the
interaction between the snake, food, and collision detection.
"""

import pygame
from typing import Tuple
from python_snake_game.snake import Snake
from python_snake_game.food import Food
from python_snake_game.collision import Collision


class Game:
    """
    Main game class that orchestrates the Snake Game.
    
    This class manages the game loop, handles user input, updates game state,
    and renders the game elements.
    """
    
    def __init__(self, screen_width: int = 800, screen_height: int = 600, 
                 grid_width: int = 40, grid_height: int = 30) -> None:
        """
        Initialize the Game with screen and grid dimensions.
        
        Args:
            screen_width: Width of the game screen in pixels
            screen_height: Height of the game screen in pixels
            grid_width: Number of grid segments horizontally
            grid_height: Number of grid segments vertically
        """
        # Screen configuration
        self.screen_width = screen_width
        self.screen_height = screen_height
        
        # Grid configuration
        self.grid_width = grid_width
        self.grid_height = grid_height
        self.segment_size = 20  # Size of each grid segment in pixels
        
        # Game objects
        self.snake = Snake(
            initial_position=(grid_width // 2 * self.segment_size, 
                             grid_height // 2 * self.segment_size),
            segment_size=self.segment_size
        )
        self.food = Food(grid_width, grid_height, self.segment_size)
        
        # Game state
        self.running = False
        self.clock = pygame.time.Clock()
        self.score = 0
        
        # Initialize pygame display
        self.screen = pygame.display.set_mode((screen_width, screen_height))
        pygame.display.set_caption("Python Snake Game")
        
    def handle_input(self) -> None:
        """
        Handle user input for controlling the snake.
        
        Processes keyboard events to change the snake's direction.
        """
        for event in pygame.event.get():
            if event.type == pygame.QUIT:
                self.running = False
            elif event.type == pygame.KEYDOWN:
                if event.key == pygame.K_UP:
                    self.snake.change_direction((0, -1))
                elif event.key == pygame.K_DOWN:
                    self.snake.change_direction((0, 1))
                elif event.key == pygame.K_LEFT:
                    self.snake.change_direction((-1, 0))
                elif event.key == pygame.K_RIGHT:
                    self.snake.change_direction((1, 0))
                    
    def update_game_state(self) -> None:
        """
        Update the game state for one frame.
        
        This includes moving the snake, checking for collisions,
        and updating the score when food is eaten.
        """
        # Move the snake
        self.snake.move()
        
        # Check for food collision
        if Collision.check_food_collision(self.snake, self.food):
            # Grow the snake
            self.snake.grow()
            # Generate new food
            self.food.generate_food()
            # Increase score
            self.score += 10
            
        # Check for self collision
        if Collision.check_self_collision(self.snake):
            self.running = False
            
    def render(self) -> None:
        """
        Render all game elements to the screen.
        
        Draws the snake, food, and score on the game screen.
        """
        # Fill the screen with black background
        self.screen.fill((0, 0, 0))
        
        # Draw food
        food_pos = self.food.get_position()
        pygame.draw.rect(self.screen, (255, 0, 0), 
                        pygame.Rect(food_pos[0], food_pos[1], 
                                  self.segment_size, self.segment_size))
        
        # Draw snake
        for segment in self.snake.get_segments():
            pygame.draw.rect(self.screen, (0, 255, 0), 
                            pygame.Rect(segment[0], segment[1], 
                                      self.segment_size, self.segment_size))
        
        # Draw score
        font = pygame.font.Font(None, 36)
        score_text = font.render(f"Score: {self.score}", True, (255, 255, 255))
        self.screen.blit(score_text, (10, 10))
        
        # Update display
        pygame.display.flip()
        
    def run_game(self) -> str:
        """
        Run the main game loop.
        
        Returns:
            A string indicating the game result ("quit" or "game_over")
        """
        self.running = True
        
        while self.running:
            # Handle input
            self.handle_input()
            
            # Update game state
            self.update_game_state()
            
            # Render everything
            self.render()
            
            # Control game speed
            self.clock.tick(10)  # 10 FPS
            
        # Clean up
        pygame.display.quit()
        
        # Return game result
        if not self.running:
            return "game_over"
        else:
            return "quit"