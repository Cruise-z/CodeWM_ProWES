"""
Game orchestration module for the Python Snake Game.

This module implements the main game loop and orchestrates the interaction
between the snake, food, and collision detection systems.
"""

import pygame
from typing import Tuple
from python_snake_game.snake import Snake
from python_snake_game.food import Food
from python_snake_game.collision import Collision


class Game:
    """
    Main game class that orchestrates the game lifecycle.
    
    This class manages the game state, handles user input, updates game objects,
    and renders the game screen.
    """
    
    def __init__(self, screen_width: int = 800, screen_height: int = 600, 
                 segment_size: int = 20) -> None:
        """
        Initialize a new Game instance.
        
        Args:
            screen_width: The width of the game screen in pixels
            screen_height: The height of the game screen in pixels
            segment_size: The size of each snake segment in pixels
        """
        self.screen_width = screen_width
        self.screen_height = screen_height
        self.segment_size = segment_size
        
        # Initialize game objects
        self.snake = Snake(
            initial_position=(screen_width // 2, screen_height // 2),
            segment_size=segment_size
        )
        self.food = Food(segment_size=segment_size)
        self.collision = Collision()
        
        # Game state
        self.score = 0
        self.game_over = False
        
        # Initialize Pygame display
        pygame.display.set_mode((screen_width, screen_height))
        
    def handle_input(self) -> None:
        """
        Handle keyboard input for changing snake direction.
        """
        keys = pygame.key.get_pressed()
        
        # Define direction mappings
        directions = {
            pygame.K_UP: (0, -1),
            pygame.K_DOWN: (0, 1),
            pygame.K_LEFT: (-1, 0),
            pygame.K_RIGHT: (1, 0)
        }
        
        # Change direction based on pressed keys
        for key, direction in directions.items():
            if keys[key]:
                self.snake.change_direction(direction)
                break
    
    def update(self) -> None:
        """
        Update game state for one frame.
        
        This method handles snake movement, food generation, and collision checking.
        """
        if self.game_over:
            return
            
        # Move the snake
        self.snake.move()
        
        # Check for collisions
        # Boundary collision
        if self.collision.check_snake_boundary_collision(
            self.snake, 
            self.screen_width, 
            self.screen_height
        ):
            self.game_over = True
            return
            
        # Self collision
        if self.collision.check_snake_self_collision(self.snake):
            self.game_over = True
            return
            
        # Food collision
        if self.collision.check_snake_food_collision(self.snake, self.food):
            # Grow the snake
            self.snake.grow()
            
            # Increase score
            self.score += 10
            
            # Generate new food
            self.food.generate_food(
                self.screen_width, 
                self.screen_height, 
                self.snake.segments
            )
    
    def render(self) -> None:
        """
        Render the current game state to the screen.
        """
        # Fill screen with black
        pygame.display.get_surface().fill((0, 0, 0))
        
        # Draw snake
        for segment in self.snake.segments:
            pygame.draw.rect(
                pygame.display.get_surface(),
                (0, 255, 0),  # Green color
                pygame.Rect(segment[0], segment[1], self.segment_size, self.segment_size)
            )
        
        # Draw food
        if not self.food.is_eaten():
            pygame.draw.rect(
                pygame.display.get_surface(),
                (255, 0, 0),  # Red color
                pygame.Rect(self.food.position[0], self.food.position[1], 
                          self.segment_size, self.segment_size)
            )
        
        # Update display
        pygame.display.flip()
    
    def run_game(self) -> None:
        """
        Run the main game loop.
        
        This method initializes the game and runs until the game is over.
        """
        # Initialize Pygame clock
        clock = pygame.time.Clock()
        
        # Generate initial food
        self.food.generate_food(
            self.screen_width, 
            self.screen_height, 
            self.snake.segments
        )
        
        # Main game loop
        running = True
        while running:
            # Handle events
            for event in pygame.event.get():
                if event.type == pygame.QUIT:
                    running = False
                elif event.type == pygame.KEYDOWN:
                    if event.key == pygame.K_ESCAPE:
                        running = False
            
            # Handle input
            self.handle_input()
            
            # Update game state
            self.update()
            
            # Render graphics
            self.render()
            
            # Control game speed
            clock.tick(10)  # 10 FPS
            
            # Check if game is over
            if self.game_over:
                # Display game over message (simple text for now)
                font = pygame.font.Font(None, 36)
                text = font.render("Game Over! Press ESC to quit.", True, (255, 255, 255))
                text_rect = text.get_rect(center=(self.screen_width//2, self.screen_height//2))
                pygame.display.get_surface().blit(text, text_rect)
                pygame.display.flip()
                
                # Wait for ESC key press to exit
                waiting_for_exit = True
                while waiting_for_exit:
                    for event in pygame.event.get():
                        if event.type == pygame.QUIT:
                            waiting_for_exit = False
                            running = False
                        elif event.type == pygame.KEYDOWN:
                            if event.key == pygame.K_ESCAPE:
                                waiting_for_exit = False
                                running = False