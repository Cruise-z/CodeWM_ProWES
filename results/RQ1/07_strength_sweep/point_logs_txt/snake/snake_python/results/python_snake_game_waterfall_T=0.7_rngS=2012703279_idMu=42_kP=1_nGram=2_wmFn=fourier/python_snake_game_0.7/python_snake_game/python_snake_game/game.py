"""
Game orchestration module for the Python Snake Game.

This module implements the main game loop and manages the game lifecycle,
including handling user input, updating game state, and rendering the game.
"""

import pygame
from typing import Tuple
from python_snake_game.snake import Snake
from python_snake_game.food import Food
from python_snake_game.collision import Collision


class Game:
    """
    Main game class that orchestrates the Snake game.
    
    This class manages the game loop, handles user input, updates game state,
    and renders the game elements on screen.
    """
    
    def __init__(self, screen_width: int = 800, screen_height: int = 600, 
                 segment_size: int = 20) -> None:
        """
        Initialize the game with specified screen dimensions and segment size.
        
        Args:
            screen_width: Width of the game screen in pixels
            screen_height: Height of the game screen in pixels
            segment_size: Size of each grid segment in pixels
        """
        self.screen_width = screen_width
        self.screen_height = screen_height
        self.segment_size = segment_size
        
        # Calculate grid dimensions based on screen size and segment size
        self.grid_width = screen_width // segment_size
        self.grid_height = screen_height // segment_size
        
        # Initialize game components
        self.snake = Snake(
            initial_position=(screen_width // 2, screen_height // 2),
            segment_size=segment_size
        )
        self.food = Food(
            grid_width=self.grid_width,
            grid_height=self.grid_height,
            segment_size=segment_size
        )
        
        # Game state variables
        self.score = 0
        self.game_over = False
        
        # Initialize Pygame display
        pygame.display.set_mode((screen_width, screen_height))
        pygame.display.set_caption("Python Snake Game")
        
    def handle_input(self) -> None:
        """
        Handle user input for controlling the snake.
        
        Processes keyboard events to change the snake's direction.
        """
        for event in pygame.event.get():
            if event.type == pygame.QUIT:
                self.game_over = True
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
        and handling food consumption.
        """
        if self.game_over:
            return
            
        # Move the snake
        self.snake.move()
        
        # Get snake head position
        snake_head = self.snake.get_head_position()
        
        # Check for food collision
        if Collision.check_food_collision(
            snake_head, 
            self.food.get_position(), 
            self.segment_size
        ):
            # Grow the snake and generate new food
            self.snake.grow()
            self.food.generate_food()
            self.score += 10
        else:
            # Remove the tail segment if no food was eaten
            self.snake.segments.pop()
        
        # Check for boundary collision
        if Collision.check_boundary_collision(
            snake_head, 
            self.screen_width, 
            self.screen_height, 
            self.segment_size
        ):
            self.game_over = True
            
        # Check for self collision
        if Collision.check_self_collision(
            self.snake.get_all_segments(), 
            self.segment_size
        ):
            self.game_over = True
    
    def render(self) -> None:
        """
        Render the game elements on screen.
        
        Draws the snake, food, and score onto the game window.
        """
        # Fill the screen with black background
        pygame.display.get_surface().fill((0, 0, 0))
        
        # Draw the snake
        for segment in self.snake.get_all_segments():
            pygame.draw.rect(
                pygame.display.get_surface(),
                (0, 255, 0),  # Green color
                pygame.Rect(segment[0], segment[1], self.segment_size, self.segment_size)
            )
        
        # Draw the food
        food_pos = self.food.get_position()
        pygame.draw.rect(
            pygame.display.get_surface(),
            (255, 0, 0),  # Red color
            pygame.Rect(food_pos[0], food_pos[1], self.segment_size, self.segment_size)
        )
        
        # Display score
        font = pygame.font.Font(None, 36)
        score_text = font.render(f"Score: {self.score}", True, (255, 255, 255))
        pygame.display.get_surface().blit(score_text, (10, 10))
        
        # Update the display
        pygame.display.flip()
    
    def run_game(self) -> None:
        """
        Run the main game loop.
        
        This method controls the flow of the game, handling input,
        updating game state, and rendering the display until the game ends.
        """
        clock = pygame.time.Clock()
        
        while not self.game_over:
            # Handle user input
            self.handle_input()
            
            # Update game state
            self.update_game_state()
            
            # Render the game
            self.render()
            
            # Control game speed
            clock.tick(10)  # 10 FPS
        
        # Show game over message
        font = pygame.font.Font(None, 72)
        game_over_text = font.render("Game Over!", True, (255, 255, 255))
        text_rect = game_over_text.get_rect(center=(self.screen_width//2, self.screen_height//2))
        pygame.display.get_surface().blit(game_over_text, text_rect)
        pygame.display.flip()
        
        # Wait for a moment before quitting
        pygame.time.wait(2000)